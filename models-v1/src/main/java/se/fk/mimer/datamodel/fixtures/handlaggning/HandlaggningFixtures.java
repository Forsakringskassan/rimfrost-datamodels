package se.fk.mimer.datamodel.fixtures.handlaggning;

import se.fk.mimer.datamodel.fixtures.AnvandareFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.handlaggning.HandlaggningsIDTyp;
import se.fk.mimer.datamodel.handlaggning.Handlaggningsspecifikation;
import se.fk.mimer.datamodel.referensdata.handlaggning.HandlaggningsIDTyper;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;

public class HandlaggningFixtures
{
    private HandlaggningFixtures() {}

    public static Handlaggningsspecifikation HANDLAGGNINGSSPECIFIKATION;
    public static HandlaggningsIDTyp HANDLAGGNINGS_ID_TYP;
    public static Handlaggning HANDLAGGNING;

    public static Handlaggningsspecifikation createHandlaggningsspecifikation()
    {
        if ( HANDLAGGNINGSSPECIFIKATION == null )
        {
            HANDLAGGNINGSSPECIFIKATION = Handlaggningsspecifikation.builder()
                    .id( CompleteFixtureIDValues.HANDLAGGNINGSSPECIFIKATION_ID.toString() )
                    .bpmnUrl( "http://example.com" )
                    .namn( "testSpec" )
                    .beskrivning( "Testbeskrivning för testande under tester." )
                    .build();
        }
        return HANDLAGGNINGSSPECIFIKATION;
    }

    public static HandlaggningsIDTyp createHandlaggningsIDTyp()
    {
        if ( HANDLAGGNINGS_ID_TYP == null )
        {
            HANDLAGGNINGS_ID_TYP = HandlaggningsIDTyp.builder()
                    .id( CompleteFixtureIDValues.HANDLAGGNINGSIDTYPER_ID )
                    .version( 5 )
                    .handlaggningsIDTyper( HandlaggningsIDTyper.AST_ARENDE )
                    .build();
        }
        return HANDLAGGNINGS_ID_TYP;
    }

    public static Handlaggning createHandlaggning()
    {
        if ( HANDLAGGNING == null )
        {
            HANDLAGGNING = Handlaggning.builder()
                    .id( CompleteFixtureIDValues.HANDLAGGNING_ID )
                    .version( 1 )
                    .avserHandlaggningsspecifikation( createHandlaggningsspecifikation() )
                    .handlaggningsIDTyp( createHandlaggningsIDTyp() )
                    .handlaggningsIdVarde( createHandlaggningsIDTyp().getHandlaggningsIDTyper().toString() )
                    .skapadTS( TestValues.now().minusDays( 10 ) )
                    .avserBesvarAvAnvandare( AnvandareFixtures.createAnvandare() )
                    .avslutadTS( TestValues.now() )
                    .build();
        }
        return HANDLAGGNING;
    }
}
