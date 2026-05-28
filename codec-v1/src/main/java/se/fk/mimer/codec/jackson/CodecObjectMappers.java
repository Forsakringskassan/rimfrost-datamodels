package se.fk.mimer.codec.jackson;

import com.fasterxml.jackson.databind.ObjectMapper;
import se.fk.mimer.codec.registry.TypeRegistry;
import se.fk.mimer.codec.registry.VariantRegistry;

public final class CodecObjectMappers {

    private final ObjectMapper variantMapper;
    private final ObjectMapper rawMapper;

    public CodecObjectMappers(VariantRegistry registry, TypeRegistry typeRegistry) {
        this.variantMapper = CodecObjectMapperFactory.createVariantMapper(registry, typeRegistry);
        this.rawMapper = CodecObjectMapperFactory.createRawMapper();
    }

    public ObjectMapper variant() {
        return variantMapper;
    }

    public ObjectMapper raw() {
        return rawMapper;
    }
}
