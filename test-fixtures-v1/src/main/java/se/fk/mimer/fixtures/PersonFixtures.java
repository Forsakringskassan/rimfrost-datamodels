package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.person.EnskildNaringsidkare;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.Individ;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.person.adress.Folkbokforingsadress;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;

public class PersonFixtures
{
    public PersonFixtures()
    {
    }

    public static Folkbokforingsadress FOLKBOKFORINGSADRESS;
    public static Individ INDIVID;
    public static FysiskPerson FYSISK_PERSON;
    public static EnskildNaringsidkare ENSKILD_NARINGSIDKARE;
    public static Persontyp PERSONTYP;
    public static Persontyp JURIDISK_PERSONTYP;

    public static Folkbokforingsadress createFolkbokforingsadress()
    {
        if ( FOLKBOKFORINGSADRESS == null )
        {
            FOLKBOKFORINGSADRESS = Folkbokforingsadress.builder()
                    .id( CompleteFixtureIDValues.FOLKBOKFORINGSADRESS_ID )
                    .version( 1 )
                    .careOf( "" )
                    .utdelningsadress1( "Testvägen 1" )
                    .postnummer( "12323" )
                    .postort( "Testia" )
                    .build();
        }
        return FOLKBOKFORINGSADRESS;
    }

    public static Individ createIndivid()
    {
        if ( INDIVID == null )
        {
            INDIVID = Individ.builder()
                    .id( CompleteFixtureIDValues.INDIVID_ID )
                    .build();
        }
        return INDIVID;
    }

    public static FysiskPerson createFysiskPerson()
    {
        if( FYSISK_PERSON == null )
        {
            FYSISK_PERSON = FysiskPerson.builder()
                    .id( CompleteFixtureIDValues.FYSISKPERSON_ID.toString() )
                    .efternamn( "Testsson" )
                    .fornamn( "Test" )
                    .kon( "Man" )
                    .adress( createFolkbokforingsadress() )
                    .build();
        }
        return FYSISK_PERSON;
    }

    public static EnskildNaringsidkare createEnskildNaringsidkare()
    {
        if( ENSKILD_NARINGSIDKARE == null )
        {
            ENSKILD_NARINGSIDKARE = EnskildNaringsidkare.builder()
                    .id( CompleteFixtureIDValues.ENSKILD_NARINGSIDKARE_ID )
                    .build();
        }
        return ENSKILD_NARINGSIDKARE;
    }

    public static Persontyp createPersontyp()
    {
        if ( PERSONTYP == null )
        {
            PERSONTYP = Persontyp.builder()
                    .id( CompleteFixtureIDValues.PERSONTYP_ID )
                    .version( 1 )
                    .idTyp( IDTypFixtures.createIdTypKundid() )
                    .arEnIndivid( createIndivid() )
                    .fysiskPerson( createFysiskPerson() )
                    .enskildNaringsidkare( createEnskildNaringsidkare() )
                    .build();
        }
        return PERSONTYP;
    }

    public static Persontyp createJuridiskPersontyp()
    {
        if( JURIDISK_PERSONTYP == null )
        {
            JURIDISK_PERSONTYP = Persontyp.builder()
                    .id( CompleteFixtureIDValues.JURIDISKPERSONTYP_ID )
                    .version( 1 )
                    .idTyp( IDTypFixtures.createIdTypKortnummer() )
                    .arEnIndivid( createIndivid() )
                    .juridiskPersonForOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .enskildNaringsidkare( createEnskildNaringsidkare() )
                    .build();
        }
        return JURIDISK_PERSONTYP;
    }
}
