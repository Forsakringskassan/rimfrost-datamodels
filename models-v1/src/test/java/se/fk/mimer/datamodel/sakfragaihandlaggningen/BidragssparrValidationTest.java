package se.fk.mimer.datamodel.sakfragaihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.BidragssparrFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.BidragssparrAndringsinformation;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BidragssparrValidationTest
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
    void valid_bidragssparr_hasNoViolations()
    {
        Bidragssparr sparr = BidragssparrFixtures.createBidragssparr();
        var violations = validator.validate( sparr );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void bidragssparr_can_create_andringsinformation()
    {
        Bidragssparr sparr = BidragssparrFixtures.createBidragssparr();
        sparr.removeBidragssparrAndringsinformation();
        assertFalse( sparr.getAvserBidragssparrAndringsinformation().isPresent() );

        // Create BidragssparrAndringsinformation
        UUID uuid = UUID.randomUUID();
        int version = 3;
        String andringstyp = "Teständringstyp";
        String andringsutfall = "Teständringsutfall";
        String formansarendeId = "09877890";
        sparr.setBidragssparrAndringsinformation( uuid, version, andringstyp, andringsutfall,
                formansarendeId );

        // Assert all fields have been correctly assigned
        assertEquals( uuid, sparr.getBidragssparrAndringsinformationId().get() );
        assertEquals( version, sparr.getBidragssparrAndringsinformationVersion() );
        assertEquals( BidragssparrAndringsinformation.class,
                sparr.getAvserBidragssparrAndringsinformation().get().getClass() );
        assertEquals( uuid, sparr.getAvserBidragssparrAndringsinformation().get().getId() );
        assertEquals( version, sparr.getAvserBidragssparrAndringsinformation().get().getVersion() );
        assertEquals( sparr.getId(), sparr.getAvserBidragssparrAndringsinformation().get().getAvserBidragssparr() );
        assertEquals( sparr.getVersion(), sparr.getAvserBidragssparrAndringsinformation().get().getBidragssparrVersion() );
        assertEquals( sparr.getFaststallsForYrkande(),
                sparr.getAvserBidragssparrAndringsinformation().get().getAvserYrkande() );
        assertEquals( sparr.getYrkandeVersion(), sparr.getAvserBidragssparrAndringsinformation().get().getYrkandeVersion() );
        assertEquals( andringstyp, sparr.getAvserBidragssparrAndringsinformation().get().getAndringstyp() );
        assertEquals( andringsutfall, sparr.getAvserBidragssparrAndringsinformation().get().getAndringsutfall() );
        assertEquals( formansarendeId, sparr.getAvserBidragssparrAndringsinformation().get().getFormansarendeId() );
    }

    @Test
    void bidragssparr_can_remove_andringsinformation()
    {
        Bidragssparr sparr = BidragssparrFixtures.createBidragssparr();
        addAndringsinformation( sparr );
        sparr.removeBidragssparrAndringsinformation();

        // Assert fields are reset
        assertEquals( 0, sparr.getBidragssparrAndringsinformationVersion() );
        assertFalse( sparr.getBidragssparrAndringsinformationId().isPresent() );
        assertFalse( sparr.getAvserBidragssparrAndringsinformation().isPresent() );
    }

    @Test
    void bidragssparr_can_be_serialized()
    {
        Bidragssparr sparr = BidragssparrFixtures.createBidragssparr();
        addAndringsinformation( sparr );
        assertDoesNotThrow( () -> mapper.writeValueAsString( sparr ) );
    }

    @Test
    void bidragssparr_json_string_can_be_deserialized() throws JsonProcessingException
    {
        Bidragssparr sparr = BidragssparrFixtures.createBidragssparr();
        addAndringsinformation( sparr );
        String sparrJson = mapper.writeValueAsString( sparr );
        assertDoesNotThrow( () -> mapper.readValue( sparrJson, Bidragssparr.class ) );
        Bidragssparr deserializedSparr = (Bidragssparr) mapper.readValue( sparrJson, SakfragaStallningstagande.class );
        assertInstanceOf( Bidragssparr.class, deserializedSparr );
        assertEquals( sparr.getId(), deserializedSparr.getId() );
    }

    private void addAndringsinformation( Bidragssparr sparr )
    {
        UUID uuid = UUID.randomUUID();
        int version = 3;
        String andringstyp = "Teständringstyp";
        String andringsutfall = "Teständringsutfall";
        String formansarendeId = "09877890";
        sparr.setBidragssparrAndringsinformation( uuid, version, andringstyp, andringsutfall,
                formansarendeId );
    }
}
