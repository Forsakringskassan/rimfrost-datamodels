package se.fk.mimer.codec.jsonld.builder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import se.fk.mimer.codec.exceptions.JsonLdMappingException;
import se.fk.mimer.codec.jsonld.JsonLdKeys;
import se.fk.mimer.codec.jsonld.context.JsonLdPrefix;
import se.fk.mimer.codec.jsonld.field.FieldNameResolver;
import se.fk.mimer.codec.registry.TypeRegistry;

import java.util.Map;

/**
 * Traverserar ett {@link JsonNode}-träd rekursivt och producerar
 * ett JSON-LD-kompatibelt träd.
 *
 *<p> En nod behandlas som graf-nod om den fyller bägge kraven:
 * <ol>
 *     <li>JSON-objektet har ett {@code id}-fält</li>
 *     <li>Klassen är registrerad i {@link TypeRegistry}</li>
 * </ol>
 */
public class NodeTraverser {

    private final FieldNameResolver fieldResolver;
    private final TypeRegistry typeRegistry;
    private final Map<String, Map<String, Class<?>>> fieldToClassByOwner;
    private final ObjectMapper mapper;

    public NodeTraverser(
            FieldNameResolver fieldResolver,
            TypeRegistry typeRegistry,
            Map<String, Map<String, Class<?>>> fieldToClassByOwner,
            ObjectMapper mapper)
    {
        this.fieldResolver = fieldResolver;
        this.typeRegistry = typeRegistry;
        this.fieldToClassByOwner = fieldToClassByOwner;
        this.mapper = mapper;
    }

    /**
     * Traverserar källnoden rekursivt och producerar ett JSON-LD-taggat träd.
     *
     * @param source källnod
     * @param declaredClass deklarerad Java-klass för noden
     * @return JSON-LD kompatibel {@link ObjectNode}
     * @throws JsonLdMappingException om ett objekt eller arrayfält saknar mapping
     */
    public ObjectNode traverse(JsonNode source, Class<?> declaredClass) {
        ObjectNode out = mapper.createObjectNode();
        boolean isGraphNode = isGraphNode(source, declaredClass);

        Class<?> actualClass = isGraphNode
                ? resolveActualClass(source, declaredClass)
                : declaredClass;

        if (isGraphNode) {
            String uuid = source.get("id").asText();
            out.put(JsonLdKeys.ID, JsonLdPrefix.META.apply(uuid));
            out.put(JsonLdKeys.TYPE, JsonLdPrefix.DOMAIN.apply(actualClass.getSimpleName()));
            out.put(JsonLdKeys.TYPE_ID, typeRegistry.typeIdForClass(actualClass));
        }

        source.properties().forEach(entry -> {
            String rawKey = entry.getKey();
            JsonNode value = entry.getValue();

            if (JsonLdKeys.VARIANT.equals(rawKey)) return;

            String mappedKey = fieldResolver.resolve(rawKey);
            // Vandra upp hierarkin för att hitta rätt typ för fältet
            Class<?> nested = resolveFieldClass(actualClass, rawKey);

            if (value.isObject()) {
                out.set(mappedKey, traverse(value, nested));
            } else if (value.isArray()) {
                out.set(mappedKey, traverseArray(value, nested));
            } else {
                out.set(mappedKey, value);
            }
        });

        return out;
    }

    /**
     * Letar efter fälttypen längs hela arvshierarkin för actualClass.
     * Börjar i den mest specifika klassen och vandrar mot Object.
     */
    private Class<?> resolveFieldClass(Class<?> actualClass, String fieldName) {
        Class<?> current = actualClass;
        while (current != null && current != Object.class) {
            Map<String, Class<?>> fieldsForClass =
                    fieldToClassByOwner.get(current.getSimpleName());
            if (fieldsForClass != null) {
                Class<?> found = fieldsForClass.get(fieldName);
                if (found != null) return found;
            }
            current = current.getSuperclass();
        }
        return Object.class;
    }

    private boolean isGraphNode(JsonNode source, Class<?> declaredClass) {
        if (!source.has("id")) return false;
        return typeRegistry.isRegistered(declaredClass);
    }

    private Class<?> resolveActualClass(JsonNode source, Class<?> declaredClass) {
        JsonNode variantNode = source.get(JsonLdKeys.VARIANT);
        if (variantNode == null || variantNode.isNull()) {
            return declaredClass;
        }
        String variant = variantNode.asText();
        if (variant.isBlank()) {
            return declaredClass;
        }
        Class<?> resolved = typeRegistry.classForVariantName(variant);
        return resolved != null ? resolved : declaredClass;
    }

    private ArrayNode traverseArray(JsonNode array, Class<?> nestedClass) {
        ArrayNode out = mapper.createArrayNode();
        array.forEach(item -> {
            if (item.isObject()) out.add(traverse(item, nestedClass));
            else out.add(item);
        });
        return out;
    }
}
