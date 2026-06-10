package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.AnknytandeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.BerattigadeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;

import java.util.List;

public class SakfragetypFixtures
{
    public SakfragetypFixtures()
    {
    }

    public static Sakfragetyp SAKFRAGETYP;

    public static Sakfragetyp createSakfragetyp()
    {
        if ( SAKFRAGETYP == null )
        {
            SAKFRAGETYP = Sakfragetyp.builder()
                    .id( CompleteFixtureIDValues.SAKFRAGETYP_ID )
                    .version( 1 )
                    .beskrivning( "Testsakfråga" )
                    .tillhorProdukt( List.of( ProduktFixtures.createProdukt() ) )
                    .berattigadSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING )
                    .anknytandeSakfragetyp( AnknytandeSakfragetyper.BIDRAGSSPARR )
                    .sakfragetypkategori( Sakfragetypkategorier.DAGERSATTNING )
                    .initierasAvIngangar( List.of( IngangFixtures.createIngang() ) )
                    .build();
        }
        return  SAKFRAGETYP;
    }
}
