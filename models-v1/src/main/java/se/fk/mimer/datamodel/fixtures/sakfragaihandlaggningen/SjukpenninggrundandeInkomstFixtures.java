package se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.SakfragetypFixtures;
import se.fk.mimer.datamodel.fixtures.inkomst.InkomstFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.SFBInkomsttyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SFBInkomsttyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SjukpenninggrundandeInkomst;

import java.util.List;

public class SjukpenninggrundandeInkomstFixtures
{
    public SjukpenninggrundandeInkomstFixtures()
    {
    }

    public static SFBInkomsttyp SFB_INKOMSTTYP;
    public static SjukpenninggrundandeInkomst SJUKPENNINGGRUNDANDE_INKOMST;

    public static SFBInkomsttyp createSFBInkomsttyp()
    {
        if ( SFB_INKOMSTTYP == null )
        {
            SFB_INKOMSTTYP = SFBInkomsttyp.builder()
                    .id( CompleteFixtureIDValues.SFBINKOMSTTYPER_ID )
                    .version( 1 )
                    .SFBInkomstTyp( SFBInkomsttyper.SGI_A )
                    .build();
        }
        return SFB_INKOMSTTYP;
    }

    public static SjukpenninggrundandeInkomst createSjukpenninggrundandeInkomst()
    {
        if ( SJUKPENNINGGRUNDANDE_INKOMST == null )
        {
            SJUKPENNINGGRUNDANDE_INKOMST = SjukpenninggrundandeInkomst.builder()
                    .SFBInkomstTyp( createSFBInkomsttyp() )
                    .SFBInkomstBelopp( 200.0 )
                    .SFBInkomstDatum( TestValues.now().minusDays( 25 ) )
                    .SFBInkomstFrom( TestValues.now().minusDays( 25 ) )
                    .SFBInkomstTom( TestValues.now().minusDays( 10 ) )
                    .periodisering( ErsattningFixtures.createPeriodisering() )
                    .avserInkomst( List.of( InkomstFixtures.createInkomstAvTjanst() ) )
                    .avserSakfragetyp( Sakfragetyper.SJUKPENNINGGRUNDANDE_INKOMST )
                    .id( CompleteFixtureIDValues.SJUKPENNINGGRUNDANDEINKOMST_ID )
                    .version( 1 )
                    .from( TestValues.now().minusDays( 25 ) )
                    .tom( TestValues.now().minusDays( 10 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1(), RegelFixtures.createGodkandRegel2() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return SJUKPENNINGGRUNDANDE_INKOMST;
    }
}
