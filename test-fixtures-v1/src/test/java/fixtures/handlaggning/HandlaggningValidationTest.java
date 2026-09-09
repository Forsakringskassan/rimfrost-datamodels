package fixtures.handlaggning;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.codec.api.Codec;
import se.fk.mimer.codec.api.EncodeRequest;
import se.fk.mimer.codec.api.MimerCodecFactory;
import se.fk.mimer.datamodel.dto.Dataleverans;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.fixtures.MetadataFixtures;
import se.fk.mimer.fixtures.handlaggning.HandlaggningFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HandlaggningValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

    @BeforeAll
    static void setupValidator() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void valid_handlaggning_hasNoViolations() {
        Handlaggning handlaggning = HandlaggningFixtures.createHandlaggning();
        var violations = validator.validate( handlaggning );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void valid_handlaggning_canBeSerialized()
    {
        Handlaggning handlaggning = HandlaggningFixtures.createHandlaggning();
        assertDoesNotThrow( () -> mapper.writeValueAsString( handlaggning ) );
    }

    @Test
    void valid_handlaggning_canBeDeserialized() throws JsonProcessingException
    {
        Handlaggning handlaggning = HandlaggningFixtures.createHandlaggning();
        String handlaggningJson = mapper.writeValueAsString( handlaggning );
        assertDoesNotThrow( () -> mapper.readValue( handlaggningJson, Handlaggning.class ) );
        Handlaggning deserializedHandlaggning = mapper.readValue( handlaggningJson, Handlaggning.class );
        assertEquals( handlaggning.getId(), deserializedHandlaggning.getId() );
    }

    @Test
    void complete_handlaggning_can_be_decoded()
    {
        //If this test fails - it might mean that the class it failed on is not registered on CodecRegistries.java
        Codec codec = MimerCodecFactory.create().getCodec();

        Handlaggning handlaggning = HandlaggningFixtures.createHandlaggning();

        Dataleverans encoded = assertDoesNotThrow(
                () ->
                        codec.encode(
                                EncodeRequest.builder()
                                        .data( handlaggning )
                                        .rawData( handlaggning )
                                        .metadata( MetadataFixtures.METADATA )
                                        .build()
                        )
        );

        assertDoesNotThrow( ()-> codec.decodeHandlaggning( encoded ) );
    }

}
