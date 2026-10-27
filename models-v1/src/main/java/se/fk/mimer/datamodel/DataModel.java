package se.fk.mimer.datamodel;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.OptBoolean;
import com.fasterxml.jackson.databind.annotation.JsonTypeResolver;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.SIMPLE_NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        requireTypeIdForSubtypes = OptBoolean.FALSE
)
@JsonTypeResolver(TypeDeductionResolverBuilder.class)
public interface DataModel {
}