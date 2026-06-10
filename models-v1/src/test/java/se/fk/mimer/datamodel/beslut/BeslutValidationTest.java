package se.fk.mimer.datamodel.beslut;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.yrkande.BeslutFixtures;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;
import se.fk.mimer.datamodel.yrkande.beslut.Avslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslut;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BeslutValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static final ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_avslutstyp_hasNoViolations() {
        Avslutstyp avslut = BeslutFixtures.createAvslutstyp();
        var violations = validator.validate( avslut );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void valid_beslut_hasNoViolations()
    {
        Beslut beslut = BeslutFixtures.createBeslut();
        var violations = validator.validate( beslut );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Disabled( "Skipped until ownership of Beslutsrader is sorted out. Composition relationship is not yet respected." )
    @Test
    void beslut_ownsBeslutsrader()
    {
        Beslut beslut = BeslutFixtures.createBeslut();
        assertEquals( 0, beslut.getBeslutsrader().size() );
        UUID id = UUID.randomUUID();
        beslut.addBeslutsrad( id, 1, Collections.emptyList() );
        assertEquals( 1, beslut.getBeslutsrader().size() );
        beslut.removeBeslutsad( id );
        assertEquals( 0, beslut.getBeslutsrader().size() );
    }

    @Test
    void valid_beslut_canBeSerialized()
    {
        Beslut beslut = BeslutFixtures.createBeslut();
        assertDoesNotThrow( () -> mapper.writeValueAsString( beslut ) );
    }

    @Test
    void valid_beslut_canBeDeserialized() throws JsonProcessingException
    {
        Beslut beslut = BeslutFixtures.createBeslut();
        String beslutJson = mapper.writeValueAsString( beslut );
        assertDoesNotThrow( () -> mapper.readValue( beslutJson, Beslut.class ) );
        Beslut deserializedBeslut = mapper.readValue( beslutJson, Beslut.class );
        assertEquals( beslut.getId(), deserializedBeslut.getId() );
    }
}
