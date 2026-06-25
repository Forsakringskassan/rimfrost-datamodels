package se.fk.mimer.codec.jsonld.field;

import se.fk.mimer.codec.api.MimerCodecFactory;
import se.fk.mimer.codec.jsonld.builder.NodeTraverser;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;


/**
 * Bygger en mappning från JSON-fältnamn -> Java klass via reflektion.
 *
 * <p>
 *     Skannar en samling klasser och letar efter fält vars typ
 *     också finns i samlingen - dessa utgör graf-noder som {@link NodeTraverser}
 *     behöver känna till.
 *
 * <p>
 *     Körs en gång vid uppstart i {@link MimerCodecFactory}
 */
public class FieldToClassMapBuilder {

    private FieldToClassMapBuilder() {}

    /**
     * Bygger en mappning: ägarklass -> (fältnamn -> fälttyp).
     * Löser kollisioner där olika klasser delar fältnamn men har olika typer.
     */
    public static Map<String, Map<String, Class<?>>> build(
            Collection<Class<?>> registeredClasses)
    {
        Map<String, Map<String, Class<?>>> map = new HashMap<>();

        for (Class<?> clazz : registeredClasses) {
            // Iterera varje klass i hierarkin separat
            Class<?> current = clazz;
            while (current != null && current != Object.class) {
                for (Field field : current.getDeclaredFields()) {
                    Class<?> fieldType = resolvedFieldType(field);
                    if (fieldType != null && registeredClasses.contains(fieldType)) {
                        // Nyckel = deklarerande klass, inte subklassen
                        map.computeIfAbsent(current.getSimpleName(), k -> new HashMap<>())
                                .put(field.getName(), fieldType);
                    }
                }
                current = current.getSuperclass();
            }
        }

        Map<String, Map<String, Class<?>>> immutable = new HashMap<>();
        map.forEach((k, v) -> immutable.put(k, Map.copyOf(v)));
        return Map.copyOf(immutable);
    }

    private static List<Field> getAllFields(Class<?> clazz)
    {
        List<Field> fields = new ArrayList<>();
        Class<?> current = clazz;

        while (current != null && current != Object.class) {
            fields.addAll(Arrays.asList(current.getDeclaredFields()));
            current = current.getSuperclass();
        }
        return fields;
    }

    private static Class<?> resolvedFieldType(Field field) {
        Class<?> type = field.getType();

        if (type.isPrimitive() || type == String.class) {
            return null;
        }
        if (type.isEnum()) {
            return null;
        }

        if (Collection.class.isAssignableFrom(type))
        {
            try {
                ParameterizedType pt = (ParameterizedType) field.getGenericType();
                Type typeArg = pt.getActualTypeArguments()[0];

                if (typeArg instanceof Class<?> argClass) {
                    return argClass;
                }
                return null;
            }
            catch (ClassCastException e) {
                return null;
            }
        }
        return type;
    }
}
