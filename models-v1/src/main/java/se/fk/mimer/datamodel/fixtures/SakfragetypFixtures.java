package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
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
                    .tillhorProdukt( List.of( Produkttyper.BIDRAGSSPARR ) )
                    .sakfragetyp( Sakfragetyper.SJUKPENNING )
                    .sakfragetypkategori( Sakfragetypkategorier.DAGERSATTNING )
                    .initierasAvIngangar( List.of( Ingangstyper.BIDRAGSSPARR ) )
                    .build();
        }
        return  SAKFRAGETYP;
    }
}
