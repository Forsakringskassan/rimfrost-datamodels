package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.yrkande.roller.RollIResultatet;
import se.fk.mimer.fixtures.sakfragaihandlaggningen.BidragssparrFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.yrkande.RollIYrkandeFixtures;

public class RollIResultatetFixtures
{
    public RollIResultatetFixtures()
    {
    }

    public static RollIResultatet ROLL_I_RESULTATET;

    public static RollIResultatet createRollIResultatet()
    {
        if ( ROLL_I_RESULTATET == null )
        {
            ROLL_I_RESULTATET = RollIResultatet.builder()
                    .id( CompleteFixtureIDValues.ROLLIRESULTATETID )
                    .individ( IDTypFixtures.createIdTypKundid() )
                    .yrkanderoll( RollIYrkandeFixtures.createRollerPersonenYrkandetAvser() )
                    .avserSakfragaStallningstagande( BidragssparrFixtures.createBidragssparr() )
                    .avserPersontyp( PersonFixtures.createPersontyp() )
                    .build();
        }
        return ROLL_I_RESULTATET;
    }
}
