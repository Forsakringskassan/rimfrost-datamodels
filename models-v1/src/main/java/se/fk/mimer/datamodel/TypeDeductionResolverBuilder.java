package se.fk.mimer.datamodel;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder;

import java.util.Collection;

/**
 * Bygger en typdeserialiserare som läser "type" om fältet finns,
 * och annars faller tillbaka på DEDUCTION (gissning utifrån fälten).
 * Gör att JSON från före införandet av "type" fortfarande kan läsas in
 * till abstrakta basklasser som Inkomst, Adress, Lagrum m.fl.
 */
public class TypeDeductionResolverBuilder extends StdTypeResolverBuilder {

    @Override
    public TypeDeserializer buildTypeDeserializer(DeserializationConfig config,
                                                  JavaType baseType,
                                                  Collection<NamedType> subtypes) {
        TypeDeserializer medType = super.buildTypeDeserializer(config, baseType, subtypes);

        // Konkreta klasser hanteras redan av requireTypeIdForSubtypes = FALSE
        if (medType == null
                || subtypes.isEmpty()
                || (!baseType.isAbstract() && subtypes.size() <= 1)) {
            return medType;
        }

        try {
            TypeDeserializer deduction = new StdTypeResolverBuilder()
                    .init(JsonTypeInfo.Id.DEDUCTION, null)
                    .buildTypeDeserializer(config, baseType, subtypes);
            return new TypeDeductionSerializer(medType, deduction, getTypeProperty());
        } catch (IllegalStateException e) {
            // Subtyperna går inte att skilja åt på sina fält (t.ex. DataModel som helhet).
            // Då finns ingen deduction att falla tillbaka på, och "type" krävs.
            return medType;
        }
    }
}