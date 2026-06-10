package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.Stallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.Stallningstagandetyp;

public class StallningstagandeFixtures
{

    public StallningstagandeFixtures()
    {
    }

    public static Stallningstagandetyp STALLNINGSTAGANDETYP;
    public static Stallningstagande STALLNINGSTAGANDE;

    public static Stallningstagandetyp createStallningstagandetyp()
    {
        if ( STALLNINGSTAGANDETYP == null )
        {
            STALLNINGSTAGANDETYP = Stallningstagandetyp.builder()
                    .id( CompleteFixtureIDValues.STALLNINGSTAGANDETYPER_ID )
                    .version( 1 )
                    .stallningstagandetyp( Stallningstagandetyper.ARBETSFORMAGA )
                    .build();
        }
        return STALLNINGSTAGANDETYP;
    }

    public static Stallningstagande createStallningstagande()
    {
        if( STALLNINGSTAGANDE == null )
        {
            STALLNINGSTAGANDE = Stallningstagande.builder()
                    .id( CompleteFixtureIDValues.STALLNINGSTAGANDE_ID )
                    .version( 1 )
                    .beskrivning( "Testbeskrivning som ska testas under tester." )
                    .stallningstagandetyp( createStallningstagandetyp() )
                    .build();
        }
        return STALLNINGSTAGANDE;
    }
}
