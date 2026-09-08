package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretLivscykelstatus;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretOrdertyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretPlikttyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretTjanstgoringstyp;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaret;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;

import java.time.ZonedDateTime;

public class TjanstgoringFixtures
{
    public TjanstgoringFixtures()
    {
    }

    public static TjanstgoringITotalforsvaret TJANSTGORING_I_TOTALFORSVARET;
    public static TjanstgoringITotalforsvaret URALDRAD_TJANSTGORING_I_TOTALFORSVARET;

    public static TjanstgoringITotalforsvaret createTjanstgoringITotalforsvaret()
    {
        if( TJANSTGORING_I_TOTALFORSVARET == null )
        {
            TJANSTGORING_I_TOTALFORSVARET = TjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARET_ID )
                    .version( 2 )
                    .avserPerson( PersonFixtures.createPersontyp() )
                    .ersatterTjanstgoringITotalforsvaret( createUraldradTjanstgoringITotalforsvaret() )
                    .tjanstgoringstyp( TjanstgoringITotalforsvaretTjanstgoringstyp.GRUNDUTBILDNING )
                    .plikttyp( TjanstgoringITotalforsvaretPlikttyp.MILITAR )
                    .ordertyp( TjanstgoringITotalforsvaretOrdertyp.INKALLELSE )
                    .livscykelstatus( TjanstgoringITotalforsvaretLivscykelstatus.AKTIV )
                    .tjanstgoringFrom( ZonedDateTime.now().minusMonths( 1 ) )
                    .tjanstgoringTom( ZonedDateTime.now().plusMonths( 11 ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return TJANSTGORING_I_TOTALFORSVARET;
    }

    private static TjanstgoringITotalforsvaret createUraldradTjanstgoringITotalforsvaret()
    {
        if( URALDRAD_TJANSTGORING_I_TOTALFORSVARET == null )
        {
            URALDRAD_TJANSTGORING_I_TOTALFORSVARET = TjanstgoringITotalforsvaret.builder()
                    .id( CompleteFixtureIDValues.TJANSTGORINGITOTALFORSVARETGAMMAL_ID )
                    .version( 1 )
                    .avserPerson( PersonFixtures.createPersontyp() )
                    .ersatterTjanstgoringITotalforsvaret( null )
                    .tjanstgoringstyp( TjanstgoringITotalforsvaretTjanstgoringstyp.REPETITIONSUTBILDNING )
                    .plikttyp( TjanstgoringITotalforsvaretPlikttyp.MILITAR )
                    .ordertyp( TjanstgoringITotalforsvaretOrdertyp.INKALLELSE )
                    .livscykelstatus( TjanstgoringITotalforsvaretLivscykelstatus.ANNULLERAD )
                    .tjanstgoringFrom( ZonedDateTime.now().minusMonths( 12 ) )
                    .tjanstgoringTom( ZonedDateTime.now().minusMonths( 1 ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return URALDRAD_TJANSTGORING_I_TOTALFORSVARET;
    }
}
