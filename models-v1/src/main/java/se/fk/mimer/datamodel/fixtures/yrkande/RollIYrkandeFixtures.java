package se.fk.mimer.datamodel.fixtures.yrkande;

import se.fk.mimer.datamodel.fixtures.IDTypFixtures;
import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkanderollTyper;
import se.fk.mimer.datamodel.yrkande.roller.RollIYrkande;
import se.fk.mimer.datamodel.yrkande.roller.Yrkanderoll;

public class RollIYrkandeFixtures
{
    private RollIYrkandeFixtures()
    {
    }

    public static Yrkanderoll YRKANDEROLL;
    public static Yrkanderoll YRKANDEROLL_DENSOMSAKFRAGANAVSER;
    public static RollIYrkande ROLL_I_YRKANDE_SOKANDE;
    public static RollIYrkande ROLL_I_YRKANDE_DENSOMSAKFRAGANAVSER;

    public static Yrkanderoll createYrkanderoll()
    {
        if ( YRKANDEROLL == null )
        {
            YRKANDEROLL = Yrkanderoll.builder()
                    .id( CompleteFixtureIDValues.YRKANDEROLL_ID )
                    .version( 1 )
                    .yrkanderollTyp( YrkanderollTyper.BAS_SOKANDE )
                    .build();
        }
        return YRKANDEROLL;
    }

    public static Yrkanderoll createRollerPersonenYrkandetAvser()
    {
        if ( YRKANDEROLL_DENSOMSAKFRAGANAVSER == null )
        {
            YRKANDEROLL_DENSOMSAKFRAGANAVSER = Yrkanderoll.builder()
                    .id( CompleteFixtureIDValues.YRKANDEROLL2_ID )
                    .version( 1 )
                    .yrkanderollTyp( YrkanderollTyper.BAS_DEN_SOM_SAKFRAGAN_AVSER )
                    .build();
        }
        return YRKANDEROLL_DENSOMSAKFRAGANAVSER;
    }

    public static RollIYrkande createRollIYrkande()
    {
        if ( ROLL_I_YRKANDE_SOKANDE == null )
        {
            ROLL_I_YRKANDE_SOKANDE = RollIYrkande.builder()
                    .id( CompleteFixtureIDValues.ROLLIYRKANDE_SOKANDE_ID )
                    .individ( IDTypFixtures.createIdTypKundid() )
                    .yrkanderoll( createYrkanderoll() )
                    .avserPersontyp( PersonFixtures.createPersontyp() )
                    .avserYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .build();
        }
        return ROLL_I_YRKANDE_SOKANDE;
    }

    public static RollIYrkande createRollPersonenYrkandetAvser()
    {
        if( ROLL_I_YRKANDE_DENSOMSAKFRAGANAVSER == null )
        {
            ROLL_I_YRKANDE_DENSOMSAKFRAGANAVSER = RollIYrkande.builder()
                    .id( CompleteFixtureIDValues.ROLLIYRKANDE_DENSOMSAKFRAGANAVSER_ID )
                    .individ( IDTypFixtures.createIdTypKundid() )
                    .yrkanderoll( createRollerPersonenYrkandetAvser() )
                    .avserPersontyp( PersonFixtures.createPersontyp() )
                    .avserYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .build();
        }
        return ROLL_I_YRKANDE_DENSOMSAKFRAGANAVSER;
    }
}
