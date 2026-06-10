package se.fk.mimer.datamodel.fixtures.handlaggning;

import se.fk.mimer.datamodel.Verksamhetslogiktyper;
import se.fk.mimer.datamodel.fixtures.BehorighetsFixtures;
import se.fk.mimer.datamodel.fixtures.IDTypFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.handlaggning.uppgift.FSSAInformationstyp;
import se.fk.mimer.datamodel.handlaggning.uppgift.Informationsobjekt;
import se.fk.mimer.datamodel.handlaggning.uppgift.Regelutfall;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgift;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsdata;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsspecifikation;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsstatustyp;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;
import se.fk.mimer.datamodel.referensdata.Uppgiftsstatus;
import se.fk.mimer.datamodel.referensdata.VerksamhetslogikBenamningar;
import se.fk.mimer.datamodel.referensdata.handlaggning.FSSAInformationstyper;
import se.fk.mimer.datamodel.referensdata.handlaggning.Regelutfallstyper;

import java.util.List;

public class UppgiftFixtures
{
    public UppgiftFixtures()
    {
    }

    public static Verksamhetslogiktyper VERKSAMHETSLOGIKTYP;
    public static Uppgiftsspecifikation UPPGIFTSSPECIFIKATION;
    public static Uppgiftsstatustyp UPPGIFTSSTATUSTYP;
    public static FSSAInformationstyp FSSA_INFORMATIONSTYP;
    public static Regelutfallstyp REGELUTFALLSTYP;
    public static Regelutfall REGELUTFALL;
    public static Informationsobjekt RESULTAT_INFORMATIONSOBJEKT;
    public static Informationsobjekt UNDERLAG_INFORMATIONSOBJEKT;
    public static Uppgiftsdata RESULTAT_UPPGIFTSDATA;
    public static Uppgiftsdata UNDERLAG_UPPGIFTSDATA;
    public static Uppgift UPPGIFT;

    public static Verksamhetslogiktyper createVerksamhetslogiktyp()
    {
        if ( VERKSAMHETSLOGIKTYP == null )
        {
            VERKSAMHETSLOGIKTYP = Verksamhetslogiktyper.builder()
                    .id( CompleteFixtureIDValues.VERKSAMHETSLOGIKTYPER_ID )
                    .version( 1 )
                    .verksamhetslogikBenamningar( VerksamhetslogikBenamningar.A )
                    .build();
        }
        return VERKSAMHETSLOGIKTYP;
    }

    public static Uppgiftsspecifikation createUppgiftsspecifikation()
    {
        if ( UPPGIFTSSPECIFIKATION == null )
        {
            UPPGIFTSSPECIFIKATION = Uppgiftsspecifikation.builder()
                    .id( CompleteFixtureIDValues.UPPGIFTSSPECIFIKATION_ID )
                    .version( 1 )
                    .namn( "Testuppgiftsspecifikation" )
                    .uppgiftsbeskrivning( "Testbeskrivning för en testuppgiftsspecifikation menat för tester." )
                    .verksamhetslogiktyp( createVerksamhetslogiktyp() )
                    .behorighetsroll( BehorighetsFixtures.createBehorighetsroll() )
                    .applikationsId( "TestId-för-BitbucketTag" )
                    .guiURL( "https://example.com" )
                    .avserRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .build();
        }
        return UPPGIFTSSPECIFIKATION;
    }

    public static Uppgiftsstatustyp createUppgiftsstatustyp()
    {
        if ( UPPGIFTSSTATUSTYP == null )
        {
            UPPGIFTSSTATUSTYP = Uppgiftsstatustyp.builder()
                    .id( CompleteFixtureIDValues.UPPGIFTSSTATUSTYPER_ID )
                    .version( 1 )
                    .uppgiftsstatus( Uppgiftsstatus.TILLDELAD )
                    .build();
        }
        return UPPGIFTSSTATUSTYP;
    }

    public static FSSAInformationstyp createFSSAInformationstyp()
    {
        if ( FSSA_INFORMATIONSTYP == null )
        {
            FSSA_INFORMATIONSTYP = FSSAInformationstyp.builder()
                    .id( CompleteFixtureIDValues.FSSAINFORMATIONSTYPER_ID )
                    .version( 1 )
                    .fssaInfo( FSSAInformationstyper.HANDLAGGNING_PAGAR )
                    .build();
        }
        return FSSA_INFORMATIONSTYP;
    }

    public static Regelutfallstyp createRegelutfallstyp()
    {
        if ( REGELUTFALLSTYP == null )
        {
            REGELUTFALLSTYP = Regelutfallstyp.builder()
                    .id( CompleteFixtureIDValues.REGELUTFALLSTYPER_ID )
                    .version( 1 )
                    .regelutfall( Regelutfallstyper.STRANG )
                    .build();
        }
        return REGELUTFALLSTYP;
    }

    public static Regelutfall createRegelutfall()
    {
        if ( REGELUTFALL == null )
        {
            REGELUTFALL = Regelutfall.builder()
                    .typ( createRegelutfallstyp() )
                    .varde( "Testutfallsvärde" )
                    .build();
        }
        return REGELUTFALL;
    }

    public static Informationsobjekt createUnderlagInformationsobjekt()
    {
        if ( UNDERLAG_INFORMATIONSOBJEKT == null )
        {
            UNDERLAG_INFORMATIONSOBJEKT = Informationsobjekt.builder()
                    .id( "informationsobjekt-underlag-testid" )
                    .version( 1 )
                    .build();
        }
        return UNDERLAG_INFORMATIONSOBJEKT;
    }

    public static Informationsobjekt createResultatInformationsobjekt()
    {
        if ( RESULTAT_INFORMATIONSOBJEKT == null )
        {
            RESULTAT_INFORMATIONSOBJEKT = Informationsobjekt.builder()
                    .id( "informationsobjekt-resultat-testid" )
                    .version( 1 )
                    .build();
        }
        return RESULTAT_INFORMATIONSOBJEKT;
    }

    public static Uppgiftsdata createUnderlagUppgiftsdata()
    {
        if ( UNDERLAG_UPPGIFTSDATA == null )
        {
            UNDERLAG_UPPGIFTSDATA = Uppgiftsdata.builder()
                    .informationsobjektsId( "informationsobjekts-testid" )
                    .informationsobjektsVersion( 1 )
                    .avserInformationsobjekt( createUnderlagInformationsobjekt() )
                    .build();
        }
        return UNDERLAG_UPPGIFTSDATA;
    }

    public static Uppgiftsdata createResultatUppgiftsdata()
    {
        if ( RESULTAT_UPPGIFTSDATA == null )
        {
            RESULTAT_UPPGIFTSDATA = Uppgiftsdata.builder()
                    .informationsobjektsId( "informationsobjekts-testid" )
                    .informationsobjektsVersion( 1 )
                    .avserInformationsobjekt( createResultatInformationsobjekt() )
                    .build();
        }
        return RESULTAT_UPPGIFTSDATA;
    }

    public static Uppgift createUppgift()
    {
        if ( UPPGIFT == null )
        {
            UPPGIFT =  Uppgift.builder()
                    .planeradTillTS( TestValues.now().plusMonths( 2 ) )
                    .utfordTS( TestValues.now() )
                    .uppgiftsstatus( createUppgiftsstatustyp() )
                    .fssaInfo( createFSSAInformationstyp() )
                    .avserUppgiftsspecifikation( createUppgiftsspecifikation() )
                    .aktivitetId( "123454321" )
                    .utfall( createRegelutfall() )
                    .id( CompleteFixtureIDValues.UPPGIFT_ID )
                    .version( 1 )
                    .skapadTS( TestValues.now().minusMonths( 1 ) )
                    .utforare( IDTypFixtures.createIdTypKortnummer() )
                    .utforsIHandlaggning( HandlaggningFixtures.createHandlaggning() )
                    .underlag( List.of( createUnderlagUppgiftsdata() ) )
                    .resultat( List.of( createResultatUppgiftsdata() ) )
                    .build();
        }
        return UPPGIFT;
    }
}
