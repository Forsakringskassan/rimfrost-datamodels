package se.fk.mimer.datamodel.fixtures.yrkande;

import se.fk.mimer.datamodel.fixtures.StallningstagandeFixtures;
import se.fk.mimer.datamodel.fixtures.handlaggning.HandlaggningFixtures;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.BidragssparrFixtures;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.ErsattningFixtures;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.RattenTillPeriodFixtures;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.SjukpenninggrundandeInkomstFixtures;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenBosattningOchEllerArbeteISverigeFixtures;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenInkomstFixtures;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenKostnadFixtures;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.Avsiktstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkandeStatus;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.yrkande.Avsiktstyp;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.datamodel.yrkande.Yrkandestatus;

import java.util.List;

public class YrkandeFixtures
{
    public YrkandeFixtures()
    {
    }

    public static Avsiktstyp AVSIKTSTYP;
    public static Yrkandestatus YRKANDESTATUS;
    public static Yrkande YRKANDE;
    public static Yrkande YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE;

    public static Avsiktstyp createAvsiktstyp()
    {
        if( AVSIKTSTYP == null )
        {
            AVSIKTSTYP = Avsiktstyp.builder()
                    .id( CompleteFixtureIDValues.AVSIKTSTYPER_ID )
                    .version( 1 )
                    .avsiktstyp( Avsiktstyper.NY )
                    .build();
        }
        return AVSIKTSTYP;
    }

    public static Yrkandestatus createYrkandestatus()
    {
        if( YRKANDESTATUS == null )
        {
            YRKANDESTATUS = Yrkandestatus.builder()
                    .id( CompleteFixtureIDValues.YRKANDESTATUS_ID )
                    .version( 1 )
                    .status( YrkandeStatus.YRKAT )
                    .build();
        }
        return YRKANDESTATUS;
    }

    public static Yrkande createYrkande()
    {
        if( YRKANDE == null )
        {
            YRKANDE = Yrkande.builder()
                    .id( CompleteFixtureIDValues.YRKANDE_ID )
                    .version( 1 )
                    .avserBeslut( List.of( BeslutFixtures.createBeslut() ) )
                    .avserBesvarAvBeslut( BeslutFixtures.createBeslut() )
                    .avserSakfragaStallningstagande( List.of( BidragssparrFixtures.createBidragssparr() ) )
                    .avsikt( createAvsiktstyp() )
                    .yrkandeDatum( TestValues.now() )
                    .avserIngang( Ingangstyper.BIDRAGSSPARR )
                    .hanterasIHandlaggningar( List.of( HandlaggningFixtures.createHandlaggning() ) )
                    .rollerIYrkandet( List.of( RollIYrkandeFixtures.createRollIYrkande(),
                            RollIYrkandeFixtures.createRollPersonenYrkandetAvser() ) )
                    .yrkandeStatus( createYrkandestatus() )
                    .from( TestValues.now() )
                    .tom( TestValues.now().plusDays( 1 ) )
                    .build();
        }
        return YRKANDE;
    }

    public static Yrkande createYrkandeWithAllSakfragaStallningstaganden()
    {
        if ( YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE == null )
        {
            YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE = createYrkande();
            Bidragssparr bsp = (Bidragssparr) YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE.getAvserSakfragaStallningstagande().stream().toList().getFirst();
            YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE.setAvserSakfragaStallningstagande( List.of(
                    bsp,
                    ErsattningFixtures.createErsattning(),
                    RattenTillPeriodFixtures.createRattenTillPeriod(),
                    SjukpenninggrundandeInkomstFixtures.createSjukpenninggrundandeInkomst(),
                    StallningstagenKostnadFixtures.createStallningstagenKostnad(),
                    StallningstagenInkomstFixtures.createInkomst(),
                    StallningstagenBosattningOchEllerArbeteISverigeFixtures.createBosattningOchEllerArbeteISverige(),
                    StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures
                            .createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner()
                    )
            );
        }
        return YRKANDE_WITH_ALL_SAKFRAGASTALLNINGSTAGANDE;
    }
}
