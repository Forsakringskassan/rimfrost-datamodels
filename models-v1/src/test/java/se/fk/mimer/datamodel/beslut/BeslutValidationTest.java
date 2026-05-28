package se.fk.mimer.datamodel.beslut;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.BeslutFixtures;
import se.fk.mimer.datamodel.yrkande.beslut.Avslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslut;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BeslutValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = new ObjectMapper()
            .registerModule( new JavaTimeModule() )
            .registerModule( new Jdk8Module() )
            .enable( DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY )
            .configure( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false )
            .disable( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES );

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

    @Disabled( "Skipped until ownership of Beslutsrader is sorted out" )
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
}
