package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparrsgrupp;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static se.fk.mimer.datamodel.fixtures.PersonFixtures.createPersontyp;
import static se.fk.mimer.datamodel.fixtures.SakfragaFixtures.createSakfragetyp;
import static se.fk.mimer.datamodel.fixtures.YrkandeFixtures.createYrkandestatus;

public class BidragssparrFixtures
{
    public BidragssparrFixtures()
    {
    }

    public static Bidragssparrsgrupp createBidragssparrsgrupp()
    {
        return Bidragssparrsgrupp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .bspnamn( "TestBidragsspärrGruppnamn" )
                .beskrivning( "Beskrivning över test Bidragsspärrgruppen" )
                .avserSakfragetyperna( List.of( SakfragaFixtures.createSakfragetyp() ) )
                .tillhorOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                .bspgrupp( Bsptyper.BSP_PARAGRAF_27_SJUKPENNING )
                .build();
    }

    public static Bidragssparr createBidragssparr()
    {
        Bidragssparr bsp = Bidragssparr.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .from( ZonedDateTime.now() )
                .tom( ZonedDateTime.now().plusDays( 1 ) )
                .yrkandestatus( createYrkandestatus() )
                .avserPersontyper( List.of( createPersontyp() ) )
                .godkandRegler( Collections.emptyList() )
                .avslagPaGrundAvRegler( Collections.emptyList() )
                .faststallsForYrkande( UUID.randomUUID() )
                .avserSakfragetyp( createSakfragetyp() )
                .formanssparr( UUID.randomUUID() )
                .yrkandeVersion( 1 )
                .utredningId( 1234509876 )
                .kundid( "1942010144441" )
                .bidragssparr( true )
                .feltyp( "Exempelfeltyp" )
                .forutsattningstyp( "Exempelförutsättningstyp" )
                .medvetenhetstyp( "Exempelmedvetenhetstyp" )
                .skalighetstyp( "Exempelskälighetstyp" )
                .oskalighetsanledning( "Exempeloskälighetstyp" )
                .anledningstypForAndradBedomning( "Exempelanledning för ändrad bedömning i Bidragsspärr" )
                .bidragssparrsstatus( "EXEMPELSTATUS" )
                .bidragssparrAndringsinformationId( null )
                .bidragssparrAndringsinformationVersion( 0 )
                .bspGrupp( createBidragssparrsgrupp() )
                .build();

        bsp.setBidragssparrAndringsinformation( UUID.randomUUID(), 1, "Teständringstyp", "Teständringsutfall", "TestförmånsärendeId" );
        return bsp;
    }
}
