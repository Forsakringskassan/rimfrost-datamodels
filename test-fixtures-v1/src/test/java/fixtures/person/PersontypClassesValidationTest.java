package fixtures.person;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.fixtures.PersonFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersontypClassesValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_person_hasNoViolations() {
        Persontyp persontyp = PersonFixtures.createPersontyp();
        var violations = validator.validate( persontyp );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void valid_fysiskPerson_hasNoViolations()
    {
        FysiskPerson person = PersonFixtures.createFysiskPerson();
        var violations = validator.validate( person );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_persontyp_canBeSerialized()
    {
        Persontyp persontyp = PersonFixtures.createPersontyp();
        assertDoesNotThrow( () -> mapper.writeValueAsString( persontyp ) );
    }

    @Test
    void valid_fysiskPerson_canBeSerialized()
    {
        FysiskPerson fysiskPerson = PersonFixtures.createFysiskPerson();
        assertDoesNotThrow( () -> mapper.writeValueAsString( fysiskPerson ) );
    }

    @Test
    void valid_persontyp_canBeDeserialized() throws JsonProcessingException
    {
        Persontyp persontyp = PersonFixtures.createPersontyp();
        String persontypJson = mapper.writeValueAsString( persontyp );
        assertDoesNotThrow( () -> mapper.readValue( persontypJson, Persontyp.class ) );
        Persontyp deserializedPersontyp = mapper.readValue( persontypJson, Persontyp.class );
        assertEquals( persontyp.getId(), deserializedPersontyp.getId() );
    }

    @Test
    void valid_fysiskPerson_canBeDeserialized() throws JsonProcessingException
    {
        FysiskPerson fysiskPerson = PersonFixtures.createFysiskPerson();
        String fysiskPersonJson = mapper.writeValueAsString( fysiskPerson );
        assertDoesNotThrow( () -> mapper.readValue( fysiskPersonJson, FysiskPerson.class ) );
        FysiskPerson deserializedFysiskPerson = mapper.readValue( fysiskPersonJson, FysiskPerson.class );
        assertEquals( fysiskPerson.getId(), deserializedFysiskPerson.getId() );
    }
}
