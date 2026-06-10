package se.fk.mimer.datamodel.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenBosattningOchEllerArbeteISverigeFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenBosattningOchEllerArbeteISverige;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagenBosattningOchEllerArbeteISverigeValidationTest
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
    void valid_bosattningEllerArbete_hasNoViolations()
    {
        StallningstagenBosattningOchEllerArbeteISverige bea = StallningstagenBosattningOchEllerArbeteISverigeFixtures.createBosattningOchEllerArbeteISverige();
        var violations = validator.validate( bea );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_bosattningEllerArbete_canBeSerialized()
    {
        StallningstagenBosattningOchEllerArbeteISverige bea = StallningstagenBosattningOchEllerArbeteISverigeFixtures.createBosattningOchEllerArbeteISverige();
        assertDoesNotThrow( () -> mapper.writeValueAsString( bea ) );
    }

    @Test
    void valid_bosattningEllerArbete_canBeDeserialized() throws JsonProcessingException
    {
        StallningstagenBosattningOchEllerArbeteISverige bea = StallningstagenBosattningOchEllerArbeteISverigeFixtures.createBosattningOchEllerArbeteISverige();
        String beaJson = mapper.writeValueAsString( bea );
        assertDoesNotThrow( () -> mapper.readValue( beaJson, StallningstagenBosattningOchEllerArbeteISverige.class ) );
        StallningstagenBosattningOchEllerArbeteISverige deserializedBea = mapper.readValue( beaJson, StallningstagenBosattningOchEllerArbeteISverige.class );
        assertEquals( bea.getId(), deserializedBea.getId() );
    }
}
