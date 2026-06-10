package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;

import java.util.List;

public class IngangFixtures
{
    public IngangFixtures()
    {
    }

    public static Ingang INGANG;

    public static Ingang createIngang()
    {
        if ( INGANG == null )
        {
            INGANG = Ingang.builder()
                    .id( CompleteFixtureIDValues.INGANG_ID )
                    .version( 1 )
                    .ingangstyp( Ingangstyper.ANSOKA_OM_SJUKPENNING )
                    .tillhorProdukt( List.of( ProduktFixtures.createProdukt() ) )
                    .beskrivning( "Testbeskrivning" )
                    .build();
        }
        return INGANG;
    }
}
