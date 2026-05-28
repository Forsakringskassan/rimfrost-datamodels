package se.fk.mimer.datamodel.produkt;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.ProduktFixtures;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProduktValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;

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
    void valid_forman_hasNoViolations()
    {
        Produkt produkt = ProduktFixtures.createForman();
        var violations = validator.validate( produkt );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }
}
