package se.fk.mimer.codec.registry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CodecRegistriesTest
{
    // -------------------------------------------------------------------------
    // VariantRegistry
    // -------------------------------------------------------------------------

    @Test
    void variantRegistry_tokenMatchesSimpleName()
    {
        VariantRegistry registry = CodecRegistries.createVariantRegistry();

        // Fångar upp stavfel som Class1Variant.class -> "Clas1Variant"
        for( Class<?> clazz : registry.getRegisteredClasses() )
        {
            String token = registry.variantForClass( clazz );
            assertEquals(
                    clazz.getSimpleName(), token,
                    "Token för " + clazz.getName() + " ska matcha getSimpleName()"
            );
        }
    }

    @Test
    void variantRegistry_mapsAreConsistent()
    {
        VariantRegistry registry = CodecRegistries.createVariantRegistry();

        // Fångar upp att classToVariant och variantToClass inte speglar varandra
        for( Class<?> clazz : registry.getRegisteredClasses() )
        {
            String token = registry.variantForClass( clazz );
            Class<?> backAgain = registry.classForVariant( token, Object.class );

            assertEquals(
                    clazz, backAgain,
                    "Round-trip class→token→class misslyckades för " + clazz.getSimpleName()
            );
        }
    }

    // -------------------------------------------------------------------------
    // TypeRegistry
    // -------------------------------------------------------------------------

    @Test
    void typeRegistry_tokenMatchesSimpleName()
    {
        TypeRegistry registry = CodecRegistries.createTypeRegistry();

        for( Class<?> clazz : registry.getRegisteredClasses() )
        {
            String typeId = registry.typeIdForClass( clazz );
            String token = typeId.split( ":" )[ 3 ];

            assertEquals(
                    clazz.getSimpleName(), token,
                    "Token för " + clazz.getName() + " ska matcha getSimpleName()"
            );
        }
    }

    @Test
    void typeRegistry_mapsAreConsistent()
    {
        TypeRegistry registry = CodecRegistries.createTypeRegistry();

        for( Class<?> clazz : registry.getRegisteredClasses() )
        {
            String typeId = registry.typeIdForClass( clazz );
            Class<?> backAgain = registry.classForTypeId( typeId );

            assertEquals(
                    clazz, backAgain,
                    "Round-trip class→typeId→class misslyckades för " + clazz.getSimpleName()
            );
        }
    }
}