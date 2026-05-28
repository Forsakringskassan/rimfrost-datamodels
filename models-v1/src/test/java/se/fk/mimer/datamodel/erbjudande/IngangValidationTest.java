package se.fk.mimer.datamodel.erbjudande;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.IngangFixtures;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class IngangValidationTest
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
    void valid_ingang_hasNoViolations()
    {
        Ingang ingang = IngangFixtures.createIngang();
        var violations = validator.validate( ingang );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }
}
