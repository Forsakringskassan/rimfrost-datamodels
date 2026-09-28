package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.anvandare.Anvandare;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangderClass;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangdsgrupperClass;
import se.fk.mimer.datamodel.anvandare.Team;
import se.fk.mimer.datamodel.anvandare.Teamtyp;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangderEnum;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangdsgrupperEnum;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.referensdata.anvandare.Teamtyper;

import java.util.List;

public class AnvandareFixtures
{
    public AnvandareFixtures()
    {
    }

    public static Teamtyp TEAMTYP;
    public static Team TEAM;
    public static ErbjudnaDatamangdsgrupperClass ERBJUDNA_DATAMANGDSGRUPPER;
    public static ErbjudnaDatamangderClass ERBJUDNA_DATAMANGDER;
    public static Anvandare ANVANDARE;

    public static Teamtyp createTeamtyp()
    {
        if( TEAMTYP == null )
        {
            TEAMTYP = Teamtyp.builder()
                    .id( CompleteFixtureIDValues.TEAMTYPER_ID )
                    .version( 1 )
                    .teamtyp( Teamtyper.UTVECKLINGSTEAM )
                    .build();
        }
        return TEAMTYP;
    }

    public static Team createTeam()
    {
        if( TEAM == null )
        {
            TEAM = Team.builder()
                    .id( CompleteFixtureIDValues.TEAM_ID )
                    .version( 1 )
                    .namn( "Testteam" )
                    .teamtyp( createTeamtyp() )
                    .tillhorOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .kontaktAnvandare( CompleteFixtureIDValues.ANVANDARE_ID )
                    .build();
        }
        return TEAM;
    }

    public static ErbjudnaDatamangdsgrupperClass createErbjudnaDatamangdsgrupper()
    {
        if (ERBJUDNA_DATAMANGDSGRUPPER == null )
        {
            ERBJUDNA_DATAMANGDSGRUPPER = ErbjudnaDatamangdsgrupperClass.builder()
                    .id( CompleteFixtureIDValues.ERBJUDNADATAMANGDSGRUPPER_ID )
                    .version( 1 )
                    .namn( "TestErbjudnaDatamängdsgrupper" )
                    .beskrivning( "Testbeskrivning för testande under tester" )
                    .erbjudnaDatamangdsgrupperEnum( ErbjudnaDatamangdsgrupperEnum.FASTSTALLDA_DAGPENNINGAR_SFB )
                    .build();
        }
        return ERBJUDNA_DATAMANGDSGRUPPER;
    }

    public static ErbjudnaDatamangderClass createErbjudnaDatamangder()
    {
        if (ERBJUDNA_DATAMANGDER == null )
        {
            ERBJUDNA_DATAMANGDER = ErbjudnaDatamangderClass.builder()
                    .id( CompleteFixtureIDValues.ERBJUDNADATAMANGDER_ID )
                    .version( 1 )
                    .namn( "TestErbjudnaDatamängder" )
                    .beskrivning( "Testbeskrivning för testande under tester" )
                    .erbjudnaDatamangderEnum( ErbjudnaDatamangderEnum.FASTSTALLD_SJUKPENNING )
                    .tillhorErbjudanDatamangdsgrupp( createErbjudnaDatamangdsgrupper() )
                    .build();
        }
        return ERBJUDNA_DATAMANGDER;
    }

    public static Anvandare createAnvandare()
    {
        if ( ANVANDARE == null )
        {
            ANVANDARE = Anvandare.builder()
                    .id( CompleteFixtureIDValues.ANVANDARE_ID )
                    .version( 1 )
                    .idTyp( IDTypFixtures.createIdTypKortnummer() )
                    .harErbjudnaDatamangder( List.of( createErbjudnaDatamangder() ) )
                    .tillhorErbjudnaDatamangdsgrupper( List.of( createErbjudnaDatamangdsgrupper() ) )
                    .harBehorighetsroll( List.of( BehorighetsFixtures.createBehorighetsroll() ) )
                    .tillhorBehorighetsgrupper( List.of( BehorighetsFixtures.createBehorighetsgrupper() ) )
                    .avserOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .harYrkesroll( BehorighetsFixtures.createYrkesroll() )
                    .tillhorTeam( List.of( createTeam() ) )
                    .build();
        }
        return ANVANDARE;
    }
}
