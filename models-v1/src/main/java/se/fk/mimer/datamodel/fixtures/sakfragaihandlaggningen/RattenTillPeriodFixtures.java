package se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.SakfragetypFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.RattenTillPeriod;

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
