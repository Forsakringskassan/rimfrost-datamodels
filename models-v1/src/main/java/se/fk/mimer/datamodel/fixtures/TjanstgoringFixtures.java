package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringsPlikttyper;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringsStatustyper;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.Tjanstgoringstyper;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.PlikttypForTjanstgoringITotalforsvaret;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaret;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretTyp;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringsstatusForTjanstgoringITotalforsvaret;

import java.time.ZonedDateTime;

public class TjanstgoringFixtures
{
    public TjanstgoringFixtures()
    {
    }

    public static TjanstgoringITotalforsvaretTyp TJANSTGORING_I_TOTALFORSVARET_TYP;
    public static TjanstgoringITotalforsvaretTyp URALDRAD_TJANSTGORING_I_TOTALFORSVARET_TYP;
    public static PlikttypForTjanstgoringITotalforsvaret PLIKTTYP_FOR_TJANSTGORING_I_TOTALFORSVARET;
    public static TjanstgoringsstatusForTjanstgoringITotalforsvaret TJANSTGORINGSSTATUS_FOR_TJANSTGORING_I_TOTALFORSVARET;
    public static TjanstgoringITotalforsvaret TJANSTGORING_I_TOTALFORSVARET;
    public static TjanstgoringITotalforsvaret URALDRAD_TJANSTGORING_I_TOTALFORSVARET;

    public static TjanstgoringITotalforsvaretTyp createTjanstgoringITotalforsvaretTyp()
    {
        if ( TJANSTGORING_I_TOTALFORSVARET_TYP == null)
        {
            TJANSTGORING_I_TOTALFORSVARET_TYP = TjanstgoringITotalforsvaretTyp.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARETTYP_ID )
                    .version( 1 )
                    .tjanstgoringstyp( Tjanstgoringstyper.TJANSTGORING_UTOVER_GRUNDUTBILDNING )
                    .build();
        }
        return TJANSTGORING_I_TOTALFORSVARET_TYP;
    }

    public static PlikttypForTjanstgoringITotalforsvaret createPlikttypForTjanstgoringITotalforsvaret()
    {
        if ( PLIKTTYP_FOR_TJANSTGORING_I_TOTALFORSVARET == null )
        {
            PLIKTTYP_FOR_TJANSTGORING_I_TOTALFORSVARET = PlikttypForTjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.PLIKTTYPFORTJANSTGORING_ID )
                    .version( 1 )
                    .tjanstgoringsPlikttyp( TjanstgoringsPlikttyper.MILITAR )
                    .build();
        }
        return PLIKTTYP_FOR_TJANSTGORING_I_TOTALFORSVARET;
    }

    public static TjanstgoringsstatusForTjanstgoringITotalforsvaret createTjanstgoringsstatusForTjanstgoringITotalforsvaret()
    {
        if ( TJANSTGORINGSSTATUS_FOR_TJANSTGORING_I_TOTALFORSVARET == null )
        {
            TJANSTGORINGSSTATUS_FOR_TJANSTGORING_I_TOTALFORSVARET = TjanstgoringsstatusForTjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGSSTATUS_ID )
                    .version( 1 )
                    .tjanstgoringsstatusTyp( TjanstgoringsStatustyper.INRYCKNING )
                    .build();
        }
        return TJANSTGORINGSSTATUS_FOR_TJANSTGORING_I_TOTALFORSVARET;
    }

    public static TjanstgoringITotalforsvaret createTjanstgoringITotalforsvaret()
    {
        if ( TJANSTGORING_I_TOTALFORSVARET == null )
        {
            TJANSTGORING_I_TOTALFORSVARET = TjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARET_ID)
                    .version( 2 )
                    .avserPerson( PersonFixtures.createFysiskPerson() )
                    .ersatterTjanstgoringITotalforsvaret( createUraldradTjanstgoringITotalforsvaret() )
                    .typAvTjanstgoringITotalforsvaret( createTjanstgoringITotalforsvaretTyp() )
                    .plikttypForTjanstgoringITotalforsvaret( createPlikttypForTjanstgoringITotalforsvaret() )
                    .tjanstgoringsstatusForTjanstgoringITotalforsvaret( createTjanstgoringsstatusForTjanstgoringITotalforsvaret() )
                    .tjanstgoringFrom( ZonedDateTime.now().minusMonths( 1 ) )
                    .tjanstgoringTom( ZonedDateTime.now().plusMonths( 11 ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return TJANSTGORING_I_TOTALFORSVARET;
    }

    private static TjanstgoringITotalforsvaretTyp createUraldradTjanstgoringITotalforsvaretTyp()
    {
        if( URALDRAD_TJANSTGORING_I_TOTALFORSVARET_TYP == null )
        {
            URALDRAD_TJANSTGORING_I_TOTALFORSVARET_TYP = TjanstgoringITotalforsvaretTyp.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARETTYPGAMMAL_ID )
                    .version( 1 )
                    .tjanstgoringstyp( Tjanstgoringstyper.GRUNDUTBILDNING )
                    .build();
        }
        return URALDRAD_TJANSTGORING_I_TOTALFORSVARET_TYP;
    }

    private static TjanstgoringITotalforsvaret createUraldradTjanstgoringITotalforsvaret()
    {
        if ( URALDRAD_TJANSTGORING_I_TOTALFORSVARET == null )
        {
            URALDRAD_TJANSTGORING_I_TOTALFORSVARET = TjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARETGAMMAL_ID )
                    .version( 1 )
                    .avserPerson( PersonFixtures.createFysiskPerson() )
                    .ersatterTjanstgoringITotalforsvaret( null )
                    .typAvTjanstgoringITotalforsvaret( createUraldradTjanstgoringITotalforsvaretTyp() )
                    .plikttypForTjanstgoringITotalforsvaret( createPlikttypForTjanstgoringITotalforsvaret() )
                    .tjanstgoringsstatusForTjanstgoringITotalforsvaret( createTjanstgoringsstatusForTjanstgoringITotalforsvaret() )
                    .tjanstgoringFrom( ZonedDateTime.now().minusMonths( 12 ) )
                    .tjanstgoringTom( ZonedDateTime.now().minusMonths( 1 ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return URALDRAD_TJANSTGORING_I_TOTALFORSVARET;
    }
}
