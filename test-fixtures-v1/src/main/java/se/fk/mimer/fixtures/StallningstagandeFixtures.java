package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.Stallningstagande;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;

public class StallningstagandeFixtures
{

    public StallningstagandeFixtures()
    {
    }

    public static Stallningstagande STALLNINGSTAGANDE;

    public static Stallningstagande createStallningstagande()
    {
        if( STALLNINGSTAGANDE == null )
        {
            STALLNINGSTAGANDE = Stallningstagande.builder()
                    .id( CompleteFixtureIDValues.STALLNINGSTAGANDE_ID )
                    .version( 1 )
                    .beskrivning( "Testbeskrivning som ska testas under tester." )
                    .stallningstagandetyp( Stallningstagandetyper.BOENDEKOSTNAD )
                    .build();
        }
        return STALLNINGSTAGANDE;
    }
}
