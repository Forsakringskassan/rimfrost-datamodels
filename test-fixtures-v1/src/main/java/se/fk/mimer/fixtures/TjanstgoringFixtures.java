package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretLivscykelstatus;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretOrdertyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretPlikttyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretTjanstgoringstyp;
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
                    .avserPerson( PersonFixtures.createFysiskPerson() )
                    .ersatterTjanstgoringITotalforsvaret( createUraldradTjanstgoringITotalforsvaret() )
                    .tjanstgoringstyp( TjanstgjoringITotalforsvaretTjanstgoringstyp.GRUNDUTBILDNING )
                    .plikttyp( TjanstgjoringITotalforsvaretPlikttyp.MILITAR )
                    .ordertyp( TjanstgjoringITotalforsvaretOrdertyp.INKALLELSE )
                    .livscykelstatus( TjanstgjoringITotalforsvaretLivscykelstatus.AKTIV )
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
                    .avserPerson( PersonFixtures.createFysiskPerson() )
                    .ersatterTjanstgoringITotalforsvaret( null )
                    .tjanstgoringstyp( TjanstgjoringITotalforsvaretTjanstgoringstyp.REPETITIONSUTBILDNING )
                    .plikttyp( TjanstgjoringITotalforsvaretPlikttyp.MILITAR )
                    .ordertyp( TjanstgjoringITotalforsvaretOrdertyp.INKALLELSE )
                    .livscykelstatus( TjanstgjoringITotalforsvaretLivscykelstatus.ANNULLERAD )
                    .tjanstgoringFrom( ZonedDateTime.now().minusMonths( 12 ) )
                    .tjanstgoringTom( ZonedDateTime.now().minusMonths( 1 ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return URALDRAD_TJANSTGORING_I_TOTALFORSVARET;
    }
}
