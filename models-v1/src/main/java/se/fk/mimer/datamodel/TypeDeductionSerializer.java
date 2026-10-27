package se.fk.mimer.datamodel;

import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

import java.io.IOException;

/**
 * Har JSON-objektet fältet "type" används det för att välja klass.
 * Saknas det (gammal JSON) väljs klass utifrån vilka fält objektet har.
 */
class TypeDeductionSerializer extends TypeDeserializer {

    private final TypeDeserializer medType;
    private final TypeDeserializer deduction;
    private final String typFalt;

    TypeDeductionSerializer(TypeDeserializer medType,
                                   TypeDeserializer deduction,
                                   String typFalt) {
        this.medType = medType;
        this.deduction = deduction;
        this.typFalt = typFalt;
    }

    @Override
    public TypeDeserializer forProperty(BeanProperty prop) {
        return new TypeDeductionSerializer(
                medType.forProperty(prop), deduction.forProperty(prop), typFalt);
    }

    @Override
    public Object deserializeTypedFromObject(JsonParser p, DeserializationContext ctxt) throws IOException {
        JsonNode node = ctxt.readTree(p);
        TypeDeserializer valt = node.has(typFalt) ? medType : deduction;

        try (JsonParser tradParser = node.traverse(p.getCodec())) {
            tradParser.nextToken();
            return valt.deserializeTypedFromObject(tradParser, ctxt);
        }
    }

    @Override
    public Object deserializeTypedFromAny(JsonParser p, DeserializationContext ctxt) throws IOException {
        if (p.currentToken() == JsonToken.START_OBJECT) {
            return deserializeTypedFromObject(p, ctxt);
        }
        return medType.deserializeTypedFromAny(p, ctxt);
    }

    @Override
    public Object deserializeTypedFromArray(JsonParser p, DeserializationContext ctxt) throws IOException {
        return medType.deserializeTypedFromArray(p, ctxt);
    }

    @Override
    public Object deserializeTypedFromScalar(JsonParser p, DeserializationContext ctxt) throws IOException {
        return medType.deserializeTypedFromScalar(p, ctxt);
    }

    @Override
    public JsonTypeInfo.As getTypeInclusion() {
        return medType.getTypeInclusion();
    }

    @Override
    public String getPropertyName() {
        return medType.getPropertyName();
    }

    @Override
    public TypeIdResolver getTypeIdResolver() {
        return medType.getTypeIdResolver();
    }

    @Override
    public Class<?> getDefaultImpl() {
        return medType.getDefaultImpl();
    }
}
