package se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen;

import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.StallningstagandeFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner;

import java.util.List;

public class StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures
{
    public StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures()
    {
    }

    public static StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner
            STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER;

    public static StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner()
    {
        if( STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER == null )
        {
            STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER =
                    StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner.builder()
                    .uppfylltKravPaKvalificering( true )
                    .undantagenKravPaKvalificering( false )
                    .stallningstagande( StallningstagandeFixtures.createStallningstagande() )
                    .id( CompleteFixtureIDValues.KVALIFICERINGELLERUNDANTAGENKVALIFICERINGFORVISSABOTSATTNINGBASERADEFORMANER_ID )
                    .version( 1 )
                    .from( TestValues.now().minusDays( 9 ) )
                    .tom( TestValues.now() )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER;
    }
}
