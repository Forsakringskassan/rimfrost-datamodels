package se.fk.mimer.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.RattenTillPeriod;
import se.fk.mimer.fixtures.PersonFixtures;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.utils.TestValues;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

import java.util.List;

public class RattenTillPeriodFixtures
{
    public RattenTillPeriodFixtures()
    {
    }

    public static RattenTillPeriod RATTEN_TILL_PERIOD;

    public static RattenTillPeriod createRattenTillPeriod()
    {
        if ( RATTEN_TILL_PERIOD == null )
        {
            RATTEN_TILL_PERIOD = RattenTillPeriod.builder()
                    .omfattningIProcent( 100.0 )
                    .avserSakfragetyp( Sakfragetyper.ANPASSNINGSBIDRAG )
                    .id( CompleteFixtureIDValues.RATTENTILLPERIOD_ID )
                    .version( 1 )
                    .from( TestValues.now().plusDays( 35 ) )
                    .tom( TestValues.now().plusDays( 45 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return RATTEN_TILL_PERIOD;
    }
}
