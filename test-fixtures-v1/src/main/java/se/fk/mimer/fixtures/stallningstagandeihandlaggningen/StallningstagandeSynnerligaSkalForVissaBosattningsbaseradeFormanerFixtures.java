package se.fk.mimer.fixtures.stallningstagandeihandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.fixtures.PersonFixtures;
import se.fk.mimer.fixtures.StallningstagandeFixtures;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.utils.TestValues;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

import java.util.List;
import java.util.UUID;

public class StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures {

    public StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures() {

    }

    public static StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner
            STALLNINGSTAGANDE_SYNNERLIGA_SKAL_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER;


    public static StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner
    createStallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner() {
        if (STALLNINGSTAGANDE_SYNNERLIGA_SKAL_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER == null) {
            STALLNINGSTAGANDE_SYNNERLIGA_SKAL_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER =
                    StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.builder()
                            .synnerligaSkalFinns(false)
                            .id(UUID.randomUUID())
                            .version(1)
                            .from(TestValues.now().minusDays(9))
                            .tom(TestValues.now())
                            .stallningstagande( StallningstagandeFixtures.createStallningstagande() )
                            .yrkandestatus(YrkandeFixtures.createYrkandestatus())
                            .avserPersontyper(List.of(PersonFixtures.createPersontyp()))
                            .faststallsForYrkande(CompleteFixtureIDValues.YRKANDE_ID)
                            .godkandRegler(List.of(RegelFixtures.createGodkandRegel1()))
                            .avslagPaGrundAvRegler(List.of(RegelFixtures.createAvslagenRegel()))
                            .build();
        }

        return STALLNINGSTAGANDE_SYNNERLIGA_SKAL_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER;
    }
}