package se.fk.mimer.datamodel.lagrum;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.regel.LagrumFixtures;
import se.fk.mimer.datamodel.regel.ParagrafArtikel;
import se.fk.mimer.datamodel.regel.Punkt;
import se.fk.mimer.datamodel.regel.Stycke;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LagrumValidationTest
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
    void valid_punkt_hasNoViolations()
    {
        Punkt punkt = LagrumFixtures.createPunkt();
        var violations = validator.validate( punkt );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_stycke_hasNoViolations()
    {
        Stycke stycke = LagrumFixtures.createStycke();
        var violations = validator.validate( stycke );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_paragrafArtikel_hasNoViolations()
    {
        ParagrafArtikel parArt = LagrumFixtures.createParagrafArtikel();
        var violations = validator.validate( parArt );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_punkt_canBeSerialized()
    {
        Punkt punkt = LagrumFixtures.createPunkt();
        assertDoesNotThrow( () -> mapper.writeValueAsString( punkt ) );
    }

    @Test
    void valid_stycke_canBeSerialized()
    {
        Stycke stycke = LagrumFixtures.createStycke();
        assertDoesNotThrow( () ->  mapper.writeValueAsString( stycke ) );
    }

    @Test
    void valid_paragrafArtikel_canBeSerialized()
    {
        ParagrafArtikel parArt = LagrumFixtures.createParagrafArtikel();
        assertDoesNotThrow( () -> mapper.writeValueAsString( parArt ) );
    }

    @Test
    void valid_punkt_canBeDeserialized() throws JsonProcessingException
    {
        Punkt punkt = LagrumFixtures.createPunkt();
        String punktJson = mapper.writeValueAsString( punkt );
        assertDoesNotThrow( () -> mapper.readValue( punktJson, Punkt.class ) );
        Punkt deserializedPunkt = mapper.readValue( punktJson, Punkt.class );
        assertEquals( punkt.getId(), deserializedPunkt.getId() );
    }

    @Test
    void valid_stycke_canBeDeserialized() throws JsonProcessingException
    {
        Stycke stycke = LagrumFixtures.createStycke();
        String styckeJson = mapper.writeValueAsString( stycke );
        assertDoesNotThrow( () -> mapper.readValue( styckeJson, Stycke.class ) );
        Stycke deserializedStycke = mapper.readValue( styckeJson, Stycke.class );
        assertEquals( stycke.getId(), deserializedStycke.getId() );
    }

    @Test
    void valid_paragrafArtikel_canBeDeserialized() throws JsonProcessingException
    {
        ParagrafArtikel parArt = LagrumFixtures.createParagrafArtikel();
        String arArtJson = mapper.writeValueAsString( parArt );
        assertDoesNotThrow( () -> mapper.readValue( arArtJson, ParagrafArtikel.class ) );
        ParagrafArtikel deserializedParArt = mapper.readValue( arArtJson, ParagrafArtikel.class );
        assertEquals( parArt.getId(), deserializedParArt.getId() );
    }
}
