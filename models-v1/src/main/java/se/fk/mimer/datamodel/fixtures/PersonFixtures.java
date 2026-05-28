package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.person.EnskildNaringsidkare;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.Individ;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.person.adress.Folkbokforingsadress;
import se.fk.mimer.datamodel.referensdata.IDTyper;

import java.util.UUID;

public class PersonFixtures
{
    public PersonFixtures()
    {
    }

    public static Folkbokforingsadress createFolkbokforingsadress()
    {
        return Folkbokforingsadress.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .careOf( "" )
                .utdelningsadress1( "Testvägen 1" )
                .postnummer( "12323" )
                .postort( "Testia" )
                .build();
    }

    public static Individ createIndivid()
    {
        return Individ.builder()
                .id( UUID.randomUUID() )
                .build();
    }

    public static FysiskPerson createFysiskPerson()
    {
        return FysiskPerson.builder()
                .id( UUID.randomUUID().toString() )
                .efternamn( "Testsson" )
                .fornamn( "Test" )
                .kon( "Man" )
                .adress( createFolkbokforingsadress() )
                .build();
    }

    public static IDTyp createIdTyp()
    {
        return IDTyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .idTyp( IDTyper.PERSONNUMMER )
                .varde( "19420101-4444" )
                .build();
    }

    public static EnskildNaringsidkare createEnskildNaringsidkare()
    {
        return EnskildNaringsidkare.builder().build();
    }

    public static Persontyp createPersontyp()
    {
        return Persontyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .idTyp( createIdTyp() )
                .arEnIndivid( createIndivid() )
                .fysiskPerson( createFysiskPerson() )
                .enskildNaringsidkare( createEnskildNaringsidkare() )
                .build();
    }
}
