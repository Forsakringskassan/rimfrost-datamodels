package se.fk.mimer.datamodel.produkt;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.ProduktFixtures;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


class ProduktTest
{
    @Test
    @Tag( "ProduktCanAddAndRemoveErbjudandenTest" )
    void FormanInstansiatesCorrectly()
    {
        Produkt produkt = ProduktFixtures.createForman();

        assertInstanceOf( Produkt.class, produkt );
        assertInstanceOf( Produkttyper.class, produkt.getProdukttyp() );
        assertNotNull( produkt.getBeskrivning() );
        produkt.setBeskrivning( "Testbeskrivning" );
        assertEquals( "Testbeskrivning", produkt.getBeskrivning() );
    }
}
