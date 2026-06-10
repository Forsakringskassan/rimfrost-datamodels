package se.fk.mimer.datamodel.sakfragaihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.Berakningsgrunder;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.ErsattningFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Berakningsgrund;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ErsattningValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

    @BeforeAll
    static void setupValidator()
    {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown()
    {
        factory.close();
    }

    @Test
    void valid_ersattning_hasNoViolations()
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        var violations = validator.validate( ersattning );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void ersattning_can_be_serialized()
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        assertDoesNotThrow( () -> mapper.writeValueAsString( ersattning ) );
    }

    @Test
    void ersattning_json_string_can_be_deserialized() throws JsonProcessingException
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        String ersJson = mapper.writeValueAsString( ersattning );
        assertDoesNotThrow( () -> mapper.readValue( ersJson, Ersattning.class ) );
        Ersattning deserializedErsattning = mapper.readValue( ersJson, Ersattning.class );
        assertEquals( ersattning.getId(), deserializedErsattning.getId() );
    }

    @Test
    void ersattning_owns_berakningsgrund()
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        assertEquals( 1, ersattning.getBerakningsgrunder().size() );
        ersattning.removeBerakningsgrund( ersattning.getBerakningsgrunder().stream().toList().get( 0 ).getId() );
        assertTrue( ersattning.getBerakningsgrunder().isEmpty() );
        addBerakningsgrund( ersattning );
        assertEquals( 1, ersattning.getBerakningsgrunder().size() );
        assertEquals( se.fk.mimer.datamodel.referensdata.sakfraga.somgerrattentill.Berakningsgrunder.ARBETSBASERAD_AKASSA.toString(), ersattning.getBerakningsgrunder().stream().toList().get( 0 ).getVarde() );
    }

    private void addBerakningsgrund( Ersattning ersattning )
    {
        ersattning.addBerakningsgrund(
                UUID.randomUUID(),
                Berakningsgrunder.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .berakningsgrunder( se.fk.mimer.datamodel.referensdata.sakfraga.somgerrattentill.Berakningsgrunder.ARBETSBASERAD_AKASSA )
                .build()
        );
    }
}
