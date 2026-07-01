package fixtures.organisation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.organisation.JuridiskFormkod;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.organisation.OrganisationsForm;
import se.fk.mimer.datamodel.organisation.OrganisationsIdentitet;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.Funktionar;
import se.fk.mimer.fixtures.OrganisationsFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrganisationValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_organisationsForm_hasNoViolations()
    {
        OrganisationsForm form = OrganisationsFixtures.createOrganisationsForm();
        var violations = validator.validate( form );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_juridiskFormkod_hasNoViolations()
    {
        JuridiskFormkod jur = OrganisationsFixtures.createJuridiskFormkod();
        var violations = validator.validate( jur );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_organisationsIdentitet_hasNoViolations()
    {
        OrganisationsIdentitet identitet = OrganisationsFixtures.createOrganisationsIdentitet();
        var violations = validator.validate( identitet );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_organisation_hasNoViolations()
    {
        Organisation org = OrganisationsFixtures.createOrganisation();
        var violations = validator.validate( org );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_organisationsenhet_hasNoViolations()
    {
        Organisationsenhet org = OrganisationsFixtures.createOrganisationsenhet();
        var violations = validator.validate( org );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_funktionar_hasNoViolations()
    {
        Funktionar funktionar = OrganisationsFixtures.createFunktionar();
        var violations = validator.validate( funktionar );
        assertTrue( violations.isEmpty(), () -> "Violations: "+ violations );
    }

    @Test
    void valid_organisation_canBeSerialized()
    {
        Organisation org = OrganisationsFixtures.createOrganisation();
        assertDoesNotThrow( () -> mapper.writeValueAsString( org ) );
    }

    @Test
    void valid_funktionar_canBeSerialized()
    {
        Funktionar funktionar = OrganisationsFixtures.createFunktionar();
        assertDoesNotThrow( () -> mapper.writeValueAsString( funktionar ) );
    }

    @Test
    void valid_organisation_canBeDeserialized() throws JsonProcessingException
    {
        Organisation org = OrganisationsFixtures.createOrganisation();
        String orgJson = mapper.writeValueAsString( org );
        assertDoesNotThrow( () -> mapper.readValue( orgJson, Organisation.class ) );
        Organisation deserializedOrg = mapper.readValue( orgJson, Organisation.class );
        assertEquals( org.getId(), deserializedOrg.getId() );
    }

    @Test
    void valid_funktionar_canBeDeserialized() throws JsonProcessingException
    {
        Funktionar funktionar = OrganisationsFixtures.createFunktionar();
        String funktionarJson = mapper.writeValueAsString( funktionar );
        assertDoesNotThrow( () -> mapper.readValue( funktionarJson, Funktionar.class ) );
        Funktionar deserializedFunktionar = mapper.readValue( funktionarJson, Funktionar.class );
        assertEquals( funktionar.getId(), deserializedFunktionar.getId() );
    }
}
