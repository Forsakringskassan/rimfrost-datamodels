package se.fk.mimer.fixtures.stallningstagandeihandlaggningen;

import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.fixtures.PersonFixtures;
import se.fk.mimer.fixtures.StallningstagandeFixtures;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.utils.TestValues;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

import java.util.List;

public class StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures
{
    public StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures()
    {
    }

    public static StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner
            STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER;

    public static StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner()
    {
        if( STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER == null )
        {
            STALLNINGSTAGEN_KVALIFICERING_ELLER_UNDANTAGEN_KVALIFICERING_FOR_VISSA_BOSATTNINGSBASERADE_FORMANER =
                    StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.builder()
                            .kvalificerad( true )
                            .overgangsbestammelsenGaller( false )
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
