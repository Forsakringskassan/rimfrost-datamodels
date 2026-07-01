package se.fk.mimer.fixtures.stallningstagandeihandlaggningen;

import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenBosattningOchEllerArbeteISverige;
import se.fk.mimer.fixtures.PersonFixtures;
import se.fk.mimer.fixtures.StallningstagandeFixtures;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.utils.TestValues;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

import java.util.List;

public class StallningstagenBosattningOchEllerArbeteISverigeFixtures
{
    public StallningstagenBosattningOchEllerArbeteISverigeFixtures()
    {
    }

    public static StallningstagenBosattningOchEllerArbeteISverige STALLNINGSTAGEN_BOSATTNING_OCH_ELLER_ARBETE_I_SVERIGE;

    public static StallningstagenBosattningOchEllerArbeteISverige createBosattningOchEllerArbeteISverige()
    {
        if ( STALLNINGSTAGEN_BOSATTNING_OCH_ELLER_ARBETE_I_SVERIGE == null )
        {
            STALLNINGSTAGEN_BOSATTNING_OCH_ELLER_ARBETE_I_SVERIGE = StallningstagenBosattningOchEllerArbeteISverige.builder()
                    .bosatt( true )
                    .arbetar( true )
                    .stallningstagande( StallningstagandeFixtures.createStallningstagande() )
                    .id( CompleteFixtureIDValues.BOSATTNINGOCHELLERARBETEISVERIGE_ID )
                    .version( 1 )
                    .from( TestValues.now().minusDays( 15 ) )
                    .tom( TestValues.now().plusDays( 3 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return STALLNINGSTAGEN_BOSATTNING_OCH_ELLER_ARBETE_I_SVERIGE;
    }
}
