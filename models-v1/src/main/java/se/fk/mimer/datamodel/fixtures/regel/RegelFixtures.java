package se.fk.mimer.datamodel.fixtures.regel;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.regel.Regel;

import java.util.List;
import java.util.UUID;

public class RegelFixtures
{
    public RegelFixtures()
    {
    }

    public static Regel GODKAND_REGEL_1;
    public static Regel GODKAND_REGEL_2;
    public static Regel AVSLAGEN_REGEL;

    public static Regel createGodkandRegel1()
    {
        if ( GODKAND_REGEL_1 == null )
        {
            GODKAND_REGEL_1 = Regel.builder()
                    .id( CompleteFixtureIDValues.GODKANDREGEL_1_ID )
                    .version( 1 )
                    .regelIdFKVERA( UUID.randomUUID() )
                    .beskrivning( "Testbeskrivning för testande under tester." )
                    .avslagstext( "Testavslag" )
                    .referensTillFordjupadRegeltolkning( "Testfördjupning för annan regeltolkning" )
                    .lagrum( List.of( LagrumFixtures.createParagrafArtikel() ) )
                    .build();
        }
        return GODKAND_REGEL_1;
    }

    public static Regel createGodkandRegel2()
    {
        if ( GODKAND_REGEL_2 == null )
        {
            GODKAND_REGEL_2 = Regel.builder()
                    .id( CompleteFixtureIDValues.GODKANDREGEL_2_ID )
                    .version( 1 )
                    .regelIdFKVERA( UUID.randomUUID() )
                    .beskrivning( "Testbeskrivning för testande under tester." )
                    .avslagstext( "Testavslag" )
                    .referensTillFordjupadRegeltolkning( "Testfördjupning för annan regeltolkning" )
                    .lagrum( List.of( LagrumFixtures.createStycke(), LagrumFixtures.createPunkt() ) )
                    .build();
        }
        return GODKAND_REGEL_2;
    }

    public static Regel createAvslagenRegel()
    {
        if ( AVSLAGEN_REGEL == null )
        {
            AVSLAGEN_REGEL = Regel.builder()
                    .id( CompleteFixtureIDValues.AVSLAGENREGEL_ID )
                    .version( 1 )
                    .regelIdFKVERA( UUID.randomUUID() )
                    .beskrivning( "Testbeskrivning för testande under tester." )
                    .avslagstext( "Testavslag" )
                    .referensTillFordjupadRegeltolkning( "Testfördjupning för annan regeltolkning" )
                    .lagrum( List.of( LagrumFixtures.createGammalParagrafArtikel() ) )
                    .build();
        }
        return AVSLAGEN_REGEL;
    }
}
