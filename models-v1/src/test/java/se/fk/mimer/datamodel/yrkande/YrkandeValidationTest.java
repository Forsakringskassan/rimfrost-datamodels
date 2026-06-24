package se.fk.mimer.datamodel.yrkande;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class YrkandeValidationTest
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
    void valid_yrkan_hasNoViolations()
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        var violations = validator.validate( yrkande );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_yrkande_canBeSerialized() throws IOException
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        assertDoesNotThrow( () -> mapper.writeValueAsString( yrkande ) );
        String yrkandeJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString( yrkande );
        Path target = Path.of( "src", "main", "java", "se", "fk", "mimer", "datamodel", "fixtures",
                "examplejson", "YrkandeExempelJSON.json" );
        Files.createDirectories(target.getParent());
        Files.writeString(target, yrkandeJson);
        assertEquals( Files.readString( target ), yrkandeJson );
    }

    @Test
    void valid_yrkande_canBeDeserialized() throws JsonProcessingException
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        String yrkandeJson = mapper.writeValueAsString( yrkande );
        assertDoesNotThrow( () -> mapper.readValue( yrkandeJson, Yrkande.class ) );
        Yrkande deserializedYrkande = mapper.readValue( yrkandeJson, Yrkande.class );
        assertEquals( yrkande.getId(), deserializedYrkande.getId() );
        assertEquals( yrkande.getAvserIngang(), deserializedYrkande.getAvserIngang() );
    }
}
