package se.fk.mimer.datamodel.sakfragaihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.ErsattningFixtures;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder;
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
        assertEquals( 1, ersattning.getBerakningsgrund().size() );
        ersattning.removeBerakningsgrund( ersattning.getBerakningsgrund().stream().toList().get( 0 ).getKod() );
        assertTrue( ersattning.getBerakningsgrund().isEmpty() );
        addBerakningsgrund( ersattning );
        assertEquals( 1, ersattning.getBerakningsgrund().size() );
        assertEquals( se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder.ARBETSBASERAD_AKASSA.getKod(), ersattning.getBerakningsgrund().stream().toList().get( 0 ).getKod() );
    }

    private void addBerakningsgrund( Ersattning ersattning )
    {
        ersattning.addBerakningsgrund( Berakningsgrunder.ARBETSBASERAD_AKASSA );
    }
}
