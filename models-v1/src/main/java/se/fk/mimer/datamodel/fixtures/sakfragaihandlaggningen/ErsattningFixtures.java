package se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen;

import se.fk.mimer.datamodel.Berakningsgrunder;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.SakfragetypFixtures;
import se.fk.mimer.datamodel.fixtures.regel.RegelFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Beloppstyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.Beloppstyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Berakningsgrund;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;

import java.util.List;

public class ErsattningFixtures
{
    public ErsattningFixtures()
    {
    }

    public static Beloppstyp BELOPPSTYP;
    public static Periodisering PERIODISERING;
    public static Ersattning ERSATTNING_GAMMAL;
    public static Ersattning ERSATTNING;

    public static Beloppstyp createBeloppstyp()
    {
        if ( BELOPPSTYP == null )
        {
            BELOPPSTYP = Beloppstyp.builder()
                    .id( CompleteFixtureIDValues.BELOPPSTYPER_ID )
                    .version( 1 )
                    .beloppstyp( Beloppstyper.GRUNDBELOPP )
                    .build();
        }
        return BELOPPSTYP;
    }

    public static Periodisering createPeriodisering()
    {
        if ( PERIODISERING == null )
        {
            PERIODISERING = Periodisering.builder()
                    .id( CompleteFixtureIDValues.PERIODISERING_ID )
                    .version( 1 )
                    .periodisering( se.fk.mimer.datamodel.referensdata.Periodisering.ENGANGS )
                    .build();
        }
        return PERIODISERING;
    }

    public static Ersattning createErsattning()
    {
        if( ERSATTNING == null )
        {
            ERSATTNING = Ersattning.builder()
                    .id( CompleteFixtureIDValues.ERSATTNING_ID )
                    .version( 2 )
                    .from( TestValues.now() )
                    .tom( TestValues.now().plusDays( 1 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel1() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .avserSakfragetyp( Sakfragetyper.ERSATTNING_FOR_TANDVARD )
                    .ersattningsBelopp( 100.0 )
                    .beloppsTyp( createBeloppstyp() )
                    .periodisering( createPeriodisering() )
                    .omfattningProcent( 100 )
                    .samordnasMedErsattningar( List.of( createOldErsattning() ) )
                    .build();

            ERSATTNING.addBerakningsgrund(
                    CompleteFixtureIDValues.BERAKNINGSGRUNDER_ID,
                    Berakningsgrunder.builder()
                            .id(CompleteFixtureIDValues.BERAKNINGSGRUNDER_ID)
                            .version(1)
                            .berakningsgrunder(se.fk.mimer.datamodel.referensdata.sakfraga.somgerrattentill.Berakningsgrunder.ARBETSBASERAD_AKASSA)
                            .build()
            );
        }

        return ERSATTNING;
    }

    private static Ersattning createOldErsattning()
    {
        if ( ERSATTNING_GAMMAL == null )
        {
            ERSATTNING_GAMMAL = Ersattning.builder()
                    .id( CompleteFixtureIDValues.ERSATTNINGGAMMAL_ID )
                    .version( 1 )
                    .from( TestValues.now() )
                    .tom( TestValues.now().plusDays( 5 ) )
                    .yrkandestatus( YrkandeFixtures.createYrkandestatus() )
                    .avserPersontyper( List.of( PersonFixtures.createPersontyp() ) )
                    .godkandRegler( List.of( RegelFixtures.createGodkandRegel2() ) )
                    .avslagPaGrundAvRegler( List.of( RegelFixtures.createAvslagenRegel() ) )
                    .faststallsForYrkande( CompleteFixtureIDValues.YRKANDE_ID )
                    .avserSakfragetyp( Sakfragetyper.ERSATTNING_FOR_TANDVARD )
                    .ersattningsBelopp( 80.0 )
                    .beloppsTyp( createBeloppstyp() )
                    .periodisering( createPeriodisering() )
                    .omfattningProcent( 80 )
                    .samordnasMedErsattningar( List.of() )
                    .berakningsgrunder( List.of() )
                    .build();
        }
        return ERSATTNING_GAMMAL;
    }
}
