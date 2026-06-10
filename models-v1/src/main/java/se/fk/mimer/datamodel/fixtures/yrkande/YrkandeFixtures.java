package se.fk.mimer.datamodel.fixtures.yrkande;

import se.fk.mimer.datamodel.fixtures.handlaggning.HandlaggningFixtures;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.BidragssparrFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.Avsiktstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkandeStatus;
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
}
