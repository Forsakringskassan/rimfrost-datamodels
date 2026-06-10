package se.fk.mimer.datamodel.fixtures.regel;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.regel.ParagrafArtikel;
import se.fk.mimer.datamodel.regel.Punkt;
import se.fk.mimer.datamodel.regel.Stycke;

public class LagrumFixtures
{
    public LagrumFixtures()
    {
    }

    public static ParagrafArtikel PARAGRAF_ARTIKEL;
    public static ParagrafArtikel PARAGRAF_ARTIKEL_GAMMAL;
    public static Stycke STYCKE;
    public static Punkt PUNKT;

    public static ParagrafArtikel createParagrafArtikel()
    {
        if ( PARAGRAF_ARTIKEL == null )
        {
            PARAGRAF_ARTIKEL = ParagrafArtikel.builder()
                    .id( CompleteFixtureIDValues.PARAGRAFARTIKEL_ID )
                    .paragrafArtikelId( "TestparagrafId010203" )
                    .paragrafArtikelNamn( "§Test, Artikel Test" )
                    .paragraBeskrivning( "Testbeskrivning för testande under tester." )
                    .avdelningNamn( "Testavdelning" )
                    .underavdelningNamn( "Testunderavdelning" )
                    .rubrik( "Testrubrik" )
                    .underrubrik( "Testunderrubrik" )
                    .referensTillAnnanForfattning( "Testbalken §3 Testkapitlet 5" )
                    .paragrafGiltigFrom( TestValues.now().minusYears( 1 ) )
                    .paragrafGiltigTom( null )
                    .build();
        }
        return PARAGRAF_ARTIKEL;
    }

    public static ParagrafArtikel createGammalParagrafArtikel()
    {
        if ( PARAGRAF_ARTIKEL_GAMMAL == null )
        {
            PARAGRAF_ARTIKEL_GAMMAL = ParagrafArtikel.builder()
                    .id( CompleteFixtureIDValues.PARAGRAFARTIKELGAMMAL_ID )
                    .paragrafArtikelId( "TestparagrafId030405" )
                    .paragrafArtikelNamn( "§Test, Artikel Test" )
                    .paragraBeskrivning( "Testbeskrivning för testande under tester." )
                    .avdelningNamn( "Testavdelning" )
                    .underavdelningNamn( "Testunderavdelning" )
                    .rubrik( "Testrubrik" )
                    .underrubrik( "Testunderrubrik" )
                    .referensTillAnnanForfattning( "Testbalken §3 Testkapitlet 3" )
                    .paragrafGiltigFrom( TestValues.now().minusYears( 5 ) )
                    .paragrafGiltigTom( TestValues.now().minusYears( 1 ) )
                    .build();
        }
        return PARAGRAF_ARTIKEL_GAMMAL;
    }

    public static Stycke createStycke()
    {
        if ( STYCKE == null )
        {
            STYCKE = Stycke.builder()
                    .styckeBeskrivning( "Testbeskrivning för testande under tester." )
                    .referensTillAnnanForfattning( "Testförfattning §4 Testkapitel 7" )
                    .id( CompleteFixtureIDValues.STYCKE_ID )
                    .build();
        }
        return STYCKE;
    }

    public static Punkt createPunkt()
    {
        if ( PUNKT == null )
        {
            PUNKT = Punkt.builder()
                    .punktSekvens( "Testsekvens" )
                    .punktBeskrivning( "Testbeskrivning för testande under tester." )
                    .referensTillAnnanForfattning( "Testförfattning §1 Testkapitel 1" )
                    .id( CompleteFixtureIDValues.PUNKT_ID )
                    .build();
        }
        return PUNKT;
    }
}
