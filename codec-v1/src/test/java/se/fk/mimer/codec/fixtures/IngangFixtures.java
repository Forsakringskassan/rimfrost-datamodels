package se.fk.mimer.codec.fixtures;

import se.fk.mimer.datamodel.fixtures.ProduktFixtures;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;

import java.util.List;
import java.util.UUID;

public class IngangFixtures
{
    public IngangFixtures()
    {
    }

    public static Ingang createIngang()
    {
        return Ingang.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .ingangstyp( Ingangstyper.ANSOKA_OM_SJUKPENNING )
                .tillhorProdukt( List.of( ProduktFixtures.createProdukt() ) )
                .beskrivning( "Testbeskrivning" )
                .build();
    }
}
