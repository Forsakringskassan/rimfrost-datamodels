package se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen;

import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.ErsattningFixtures;
import se.fk.mimer.datamodel.fixtures.inkomst.InkomstFixtures;
import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.StallningstagandeFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.BedomdInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagnaInkomsttyper;

import java.util.List;

public class StallningstagenInkomstFixtures
{
    public StallningstagenInkomstFixtures()
    {
    }

    public static StallningstagnaInkomsttyper STALLNINGSTAGNA_INKOMSTTYPER;
    public static StallningstagenInkomst STALLNINGSTAGEN_INKOMST;

    public static StallningstagnaInkomsttyper createInkomsttyp()
    {
        if( STALLNINGSTAGNA_INKOMSTTYPER == null )
        {
            STALLNINGSTAGNA_INKOMSTTYPER = StallningstagnaInkomsttyper.builder()
                    .id( CompleteFixtureIDValues.STALLNINGSTAGNAINKOMSTTYPER_ID )
                    .version( 1 )
                    .bedomdInkomst( BedomdInkomst.HUSHALLSINKOMST )
                    .build();
        }
        return STALLNINGSTAGNA_INKOMSTTYPER;
    }

    public static StallningstagenInkomst createInkomst()
    {
        if( STALLNINGSTAGEN_INKOMST == null )
        {
            STALLNINGSTAGEN_INKOMST = StallningstagenInkomst.builder()
                    .bedomdInkomstTyp( createInkomsttyp() )
                    .bedomdInkomstBelopp( 1600.0 )
                    .bedomdInkomstDatum( TestValues.now().minusDays( 6 ) )
                    .bedomdInkomstFrom( TestValues.now().minusDays( 1 ) )
                    .bedomdInkomstTom( TestValues.now().plusDays( 3 ) )
                    .periodisering( ErsattningFixtures.createPeriodisering() )
                    .avserInkomst( List.of( InkomstFixtures.createInkomstAvTjanst() ) )
                    .stallningstagande( StallningstagandeFixtures.createStallningstagande() )
                    .id( CompleteFixtureIDValues.STALLNINGSTAGENINKOMST_ID )
                    .version( 1 )
                    .from( TestValues.now().plusDays( 3 ) )
                    .tom( TestValues.now().plusDays( 10 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return STALLNINGSTAGEN_INKOMST;
    }
}
