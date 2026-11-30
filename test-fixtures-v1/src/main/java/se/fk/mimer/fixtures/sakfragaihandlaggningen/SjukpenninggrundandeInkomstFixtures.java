package se.fk.mimer.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.SFBInkomsttyper;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkandeStatus;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SFBInkomsttyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SjukpenninggrundandeInkomst;
import se.fk.mimer.datamodel.yrkande.Yrkandestatus;
import se.fk.mimer.fixtures.PersonFixtures;
import se.fk.mimer.fixtures.inkomst.InkomstFixtures;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.fixtures.utils.TestValues;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public class SjukpenninggrundandeInkomstFixtures
{
    public SjukpenninggrundandeInkomstFixtures()
    {
    }

    public static SFBInkomsttyp SFB_INKOMSTTYP;
    public static SjukpenninggrundandeInkomst SJUKPENNINGGRUNDANDE_INKOMST;

    public static SFBInkomsttyp createSFBInkomsttyp()
    {
        if( SFB_INKOMSTTYP == null )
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
        if( SJUKPENNINGGRUNDANDE_INKOMST == null )
        {
            SJUKPENNINGGRUNDANDE_INKOMST = SjukpenninggrundandeInkomst.builder()
                    .id( CompleteFixtureIDValues.SJUKPENNINGGRUNDANDEINKOMST_ID )
                    .avserSakfragetyp( Sakfragetyper.SJUKPENNINGGRUNDANDE_INKOMST )
                    .sfbInkomsttyp( createSFBInkomsttyp() )
                    .sfbInkomstBelopp( 200.0 )
                    .sfbInkomstDatum( TestValues.now().minusDays( 25 ) )
                    .sfbInkomstFrom( TestValues.now().minusDays( 25 ) )
                    .sfbInkomstTom( TestValues.now().minusDays( 10 ) )
                    .periodisering( ErsattningFixtures.createPeriodisering() )
                    .avserInkomst( List.of( InkomstFixtures.createInkomstAvTjanst() ) )
                    .version( 1 )
                    .from( TestValues.now().minusDays( 25 ) )
                    .tom( TestValues.now().minusDays( 10 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1(),
                            RegelFixtures.createGodkandRegel2() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .build();
        }
        return SJUKPENNINGGRUNDANDE_INKOMST;
    }
}
