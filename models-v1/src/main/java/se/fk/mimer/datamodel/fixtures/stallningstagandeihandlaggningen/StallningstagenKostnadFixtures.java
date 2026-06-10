package se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen;

import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.ErsattningFixtures;
import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.StallningstagandeFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.BedomdKostnad;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKostnad;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagnaKostnadstyper;

import java.util.List;

public class StallningstagenKostnadFixtures
{
    public StallningstagenKostnadFixtures()
    {
    }

    public static StallningstagnaKostnadstyper STALLNINGSTAGNA_KOSTNADSTYPER;
    public static StallningstagenKostnad STALLNINGSTAGEN_KOSTNAD;

    public static StallningstagnaKostnadstyper createStallningstagnaKostnadstyper()
    {
        if( STALLNINGSTAGNA_KOSTNADSTYPER == null )
        {
            STALLNINGSTAGNA_KOSTNADSTYPER = StallningstagnaKostnadstyper.builder()
                    .id( CompleteFixtureIDValues.STALLNINGSTAGNAKOSTNADSTYPER_ID )
                    .version( 1 )
                    .bedomdKostnad( BedomdKostnad.FORSORJNINGSKOSTNAD )
                    .build();
        }
        return STALLNINGSTAGNA_KOSTNADSTYPER;
    }

    public static StallningstagenKostnad createStallningstagenKostnad()
    {
        if ( STALLNINGSTAGEN_KOSTNAD == null )
        {
            STALLNINGSTAGEN_KOSTNAD = StallningstagenKostnad.builder()
                    .bedomdIKostnadTyp( createStallningstagnaKostnadstyper() )
                    .bedomdKonstnadBelopp( 1550.0 )
                    .bedomdKostnadDatum( TestValues.now().minusDays( 22 ) )
                    .bedomdKostnadFrom( TestValues.now().plusDays( 3 ) )
                    .bedomdKostnadTom( TestValues.now().plusDays( 22 ) )
                    .periodisering( ErsattningFixtures.createPeriodisering() )
                    .stallningstagande( StallningstagandeFixtures.createStallningstagande() )
                    .id( CompleteFixtureIDValues.STALLNINGSTAGENKOSTNAD_ID )
                    .version( 1 )
                    .from( TestValues.now().plusDays( 3 ) )
                    .tom( TestValues.now().plusDays( 22 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return STALLNINGSTAGEN_KOSTNAD;
    }
}
