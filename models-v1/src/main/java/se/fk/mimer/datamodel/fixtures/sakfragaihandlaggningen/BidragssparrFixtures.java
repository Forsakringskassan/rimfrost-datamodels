package se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.SakfragetypFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bidragssparrstyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;

import java.util.List;

public class BidragssparrFixtures
{
    public BidragssparrFixtures()
    {
    }

    public static Bidragssparr BIDRAGSSPARR;

    public static Bidragssparr createBidragssparr()
    {
        if ( BIDRAGSSPARR == null )
        {
            BIDRAGSSPARR = Bidragssparr.builder()
                    .id( CompleteFixtureIDValues.BIDRAGSSPARR_ID )
                    .version( 1 )
                    .from( TestValues.now() )
                    .tom( TestValues.now().plusDays( 1 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .avserSakfragetyp( SakfragetypFixtures.createSakfragetyp() )
                    .yrkandeVersion( 1 )
                    .utredningId( 1234509876 )
                    .kundid( "1942010144441" )
                    .bidragssparr( true )
                    .utredningstyp( "Exempelfeltyp" )
                    .forutsattningstyp( "Exempelförutsättningstyp" )
                    .medvetenhetstyp( "Exempelmedvetenhetstyp" )
                    .skalighetstyp( "Exempelskälighetstyp" )
                    .oskalighetsanledning( "Exempeloskälighetstyp" )
                    .anledningstypForAndradBedomning( "Exempelanledning för ändrad bedömning i Bidragsspärr" )
                    .bidragssparrsstatus( "EXEMPELSTATUS" )
                    .bidragssparrAndringsinformationId( null )
                    .bidragssparrAndringsinformationVersion( 0 )
                    .bidragssparrstyp( Bidragssparrstyper.KAPITEL_27_SJUKPENNING )
                    .build();

            BIDRAGSSPARR.setBidragssparrAndringsinformation( CompleteFixtureIDValues.BIDRAGSSPARRANDRINGSINFORMATION_ID, 1, "Teständringstyp", "Teständringsutfall", "TestförmånsärendeId" );
        }
        return BIDRAGSSPARR;
    }
}
