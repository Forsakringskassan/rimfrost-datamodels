package se.fk.mimer.datamodel.sakfraga;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.SakfragaFixtures;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SakfragetypValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;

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
    void valid_sakfragatyper_hasNoViolations() {
        Sakfragetyp typ = SakfragaFixtures.createSakfragetyp();
        var violations = validator.validate( typ );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }
}
