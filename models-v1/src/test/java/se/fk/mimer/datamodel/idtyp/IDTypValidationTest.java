package se.fk.mimer.datamodel.idtyp;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.fixtures.IDTypFixtures;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class IDTypValidationTest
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
    void valid_idtyp_hasNoViolations() {
        IDTyp idtyp = IDTypFixtures.createIdTypKundid();
        var violations = validator.validate( idtyp );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }
}
