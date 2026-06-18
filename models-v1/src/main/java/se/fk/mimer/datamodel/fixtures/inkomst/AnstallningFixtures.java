package se.fk.mimer.datamodel.fixtures.inkomst;

import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.fixtures.OrganisationsFixtures;
import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLon;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLoneforman;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLoneformanstyp;
import se.fk.mimer.datamodel.inkomst.anstallning.Bisyssla;
import se.fk.mimer.datamodel.referensdata.anvandare.Yrkesroller;
import se.fk.mimer.datamodel.referensdata.inkomst.Loneformaner;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;

public class AnstallningFixtures
{
    public AnstallningFixtures()
    {
    }

    public static Yrkesroll YRKESROLL;
    public static Anstallning ANSTALLNING;
    public static AvtaladLon AVTALAD_LON;
    public static AvtaladLoneformanstyp AVTALAD_LONEFORMANSTYP;
    public static AvtaladLoneforman AVTALAD_LONEFORMAN;
    public static Bisyssla BISYSSLA;

    public static Yrkesroll createYrkesroll()
    {
        if( YRKESROLL == null)
        {
            YRKESROLL = Yrkesroll.builder()
                    .id( CompleteFixtureIDValues.YRKESROLL_ID )
                    .version( 1 )
                    .yrkesroll( Yrkesroller.HANDLAGGARE )
                    .build();
        }
        return YRKESROLL;
    }

    public static Anstallning createAnstallning()
    {
        if ( ANSTALLNING == null )
        {
            ANSTALLNING = Anstallning.builder()
                    .id( CompleteFixtureIDValues.ANSTALLNING_ID )
                    .version( 1 )
                    .anstallninggradProcent( 100 )
                    .forstaAnstallningsdag( TestValues.now().minusYears( 10 ) )
                    .sistaAnstallningsdag( TestValues.now().plusDays( 5 ) )
                    .harAvtalMedOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .avserFysiskPerson( PersonFixtures.createFysiskPerson() )
                    .avserRoll( createYrkesroll() )
                    .build();
        }
        return ANSTALLNING;
    }

    public static AvtaladLon createAvtaladLon()
    {
        if ( AVTALAD_LON == null )
        {
            AVTALAD_LON = AvtaladLon.builder()
                    .id( CompleteFixtureIDValues.AVTALADLON_ID )
                    .version( 1 )
                    .gallerForAnstallning( ANSTALLNING )
                    .build();
        }
        return AVTALAD_LON;
    }

    public static AvtaladLoneformanstyp createAvtaladLoneformanstyp()
    {
        if ( AVTALAD_LONEFORMANSTYP == null )
        {
            AVTALAD_LONEFORMANSTYP = AvtaladLoneformanstyp.builder()
                    .id( CompleteFixtureIDValues.AVTALADELONEFORMANSTYPER_ID )
                    .version( 1 )
                    .loneforman( Loneformaner.FORSAKRING )
                    .build();
        }
        return AVTALAD_LONEFORMANSTYP;
    }

    public static AvtaladLoneforman createAvtaladLoneforman()
    {
        if ( AVTALAD_LONEFORMAN == null )
        {
            AVTALAD_LONEFORMAN = AvtaladLoneforman.builder()
                    .id( CompleteFixtureIDValues.AVTALADLONEFORMAN_ID )
                    .version( 1 )
                    .typAvLoneforman( createAvtaladLoneformanstyp() )
                    .gallerForAnstallning( createAnstallning() )
                    .build();
        }
        return AVTALAD_LONEFORMAN;
    }

    public static Bisyssla createBisyssla()
    {
        if( BISYSSLA == null )
        {
            BISYSSLA = Bisyssla.builder()
                    .id( CompleteFixtureIDValues.BISYSSLA_ID )
                    .version( 1 )
                    .anstallninggradProcent( 20 )
                    .forstaAnstallningsdag( TestValues.now().minusYears( 3 ) )
                    .sistaAnstallningsdag( TestValues.now().plusYears( 2 ) )
                    .harAvtalMedOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .avserFysiskPerson( PersonFixtures.createFysiskPerson() )
                    .avserRoll( createYrkesroll() )
                    .build();
        }
        return BISYSSLA;
    }
}
