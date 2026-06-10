package se.fk.mimer.datamodel.fixtures.inkomst;

import se.fk.mimer.datamodel.fixtures.PersonFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.inkomst.InkomstAvKapital;
import se.fk.mimer.datamodel.inkomst.InkomstAvNaringsverksamhet;
import se.fk.mimer.datamodel.inkomst.InkomstAvTjanst;
import se.fk.mimer.datamodel.inkomst.ersattning.Ersattningsrad;
import se.fk.mimer.datamodel.inkomst.ersattning.ErsattningsradTyp;
import se.fk.mimer.datamodel.inkomst.ersattning.Ersattningstyp;
import se.fk.mimer.datamodel.inkomst.ersattning.SpecificeradErsattningsperiod;
import se.fk.mimer.datamodel.inkomst.ersattning.UtbetaldAllmanErsattning;
import se.fk.mimer.datamodel.inkomst.ersattning.UtbetaldAllmanErsattningsrad;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningsradtyper;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningstyper;

import java.time.ZonedDateTime;
import java.util.List;

public class InkomstFixtures
{
    public InkomstFixtures()
    {
    }

    public static UtbetaldAllmanErsattning UTBETALD_ALLMAN_ERSATTNING;
    public static Ersattningstyp ERSATTNINGSTYP;
    public static UtbetaldAllmanErsattningsrad UTBETALD_ALLMAN_ERSATTNINGSRAD;
    public static ErsattningsradTyp ERSATTNINGSRAD_TYP;
    public static SpecificeradErsattningsperiod SPECIFICERAD_ERSATTNINGSPERIOD;
    public static Ersattningsrad ERSATTNINGSRAD;
    public static InkomstAvTjanst INKOMST_AV_TJANST;
    public static InkomstAvNaringsverksamhet INKOMST_AV_NARINGSVERKSAMHET;
    public static InkomstAvKapital INKOMST_AV_KAPITAL;

    private static final ZonedDateTime FROM = ZonedDateTime.now().minusYears( 1 );
    private static final ZonedDateTime TOM = ZonedDateTime.now().minusMonths( 2 );
    private static final double SUMMA = 1500.0;

    public static UtbetaldAllmanErsattning createUtbetaldAllmanErsattning()
    {
        if ( UTBETALD_ALLMAN_ERSATTNING == null )
        {
            UTBETALD_ALLMAN_ERSATTNING = UtbetaldAllmanErsattning.builder()
                    .id( CompleteFixtureIDValues.UTBETALDALLMANERSATTNING_ID )
                    .version( 1 )
                    .from( FROM )
                    .tom( TOM )
                    .ersattningsSummaForPeriod( SUMMA )
                    .build();
        }
        return UTBETALD_ALLMAN_ERSATTNING;
    }

    public static Ersattningstyp createErsattningstyp()
    {
        if ( ERSATTNINGSTYP == null )
        {
            ERSATTNINGSTYP = Ersattningstyp.builder()
                    .id( CompleteFixtureIDValues.UTBETALDALLMANERSATTNINGSRADTYPER_ID )
                    .version( 1 )
                    .ersattningstyp( Ersattningstyper.SOCIALBIDRAG )
                    .build();
        }
        return ERSATTNINGSTYP;
    }

    public static UtbetaldAllmanErsattningsrad createUtbetaldAllmanErsattningsrad()
    {
        if ( UTBETALD_ALLMAN_ERSATTNINGSRAD == null )
        {
            UTBETALD_ALLMAN_ERSATTNINGSRAD = UtbetaldAllmanErsattningsrad.builder()
                    .id( CompleteFixtureIDValues.UTBETALDALLMANERSATTNINGSRAD_ID )
                    .version( 1 )
                    .ersattningstyp( createErsattningstyp() )
                    .from( FROM )
                    .tom( TOM )
                    .belopp( SUMMA )
                    .tillhorUtbetaldAllmanErsattning( createUtbetaldAllmanErsattning() )
                    .build();
        }
        return UTBETALD_ALLMAN_ERSATTNINGSRAD;
    }

    public static ErsattningsradTyp createErsattningsradTyp()
    {
        if ( ERSATTNINGSRAD_TYP == null )
        {
            ERSATTNINGSRAD_TYP = ErsattningsradTyp.builder()
                    .id( CompleteFixtureIDValues.ERSATTNINGSRADTYPER_ID )
                    .version( 1 )
                    .ersattningsradTyp( Ersattningsradtyper.FORALDRALON )
                    .build();
        }
        return ERSATTNINGSRAD_TYP;
    }

    public static SpecificeradErsattningsperiod createSpecificeradErsattningsperiod()
    {
        if ( SPECIFICERAD_ERSATTNINGSPERIOD == null )
        {
            SPECIFICERAD_ERSATTNINGSPERIOD = SpecificeradErsattningsperiod.builder()
                    .id( CompleteFixtureIDValues.SPECIFICERADERSATTNINGSPERIOD_ID )
                    .version( 1 )
                    .from( FROM )
                    .tom( TOM )
                    .ersattningsSummaForPeriod( SUMMA )
                    .gallerForUtbetaldAllmanErsattning( createUtbetaldAllmanErsattning() )
                    .gallerForAnstallning( AnstallningFixtures.createAnstallning() )
                    .build();
        }
        return SPECIFICERAD_ERSATTNINGSPERIOD;
    }

    public static Ersattningsrad createErsattningsrad()
    {
        if ( ERSATTNINGSRAD == null )
        {
            ERSATTNINGSRAD = Ersattningsrad.builder()
                    .id( CompleteFixtureIDValues.ERSATTNINGSRAD_ID )
                    .version( 1 )
                    .ersattningsradTyp( createErsattningsradTyp() )
                    .from( FROM )
                    .tom( TOM )
                    .belopp( SUMMA )
                    .tillhorSpecificeradErsattningsperiod( createSpecificeradErsattningsperiod() )
                    .build();
        }
        return ERSATTNINGSRAD;
    }

    public static InkomstAvTjanst createInkomstAvTjanst()
    {
        if (INKOMST_AV_TJANST == null)
        {
            INKOMST_AV_TJANST = InkomstAvTjanst.builder()
                    .avserAnstallningar( List.of( AnstallningFixtures.createAnstallning() ) )
                    .avserSpecificeradeErsattningsperioder( List.of( createSpecificeradErsattningsperiod() ) )
                    .id( CompleteFixtureIDValues.INKOMSTAVTJANST_ID )
                    .version( 1 )
                    .avserFysiskPerson( PersonFixtures.createFysiskPerson() )
                    .build();
        }
        return INKOMST_AV_TJANST;
    }

    public static InkomstAvNaringsverksamhet createInkomstAvNaringsverksamhet()
    {
        if ( INKOMST_AV_NARINGSVERKSAMHET == null )
        {
            INKOMST_AV_NARINGSVERKSAMHET = InkomstAvNaringsverksamhet.builder()
                    .id( CompleteFixtureIDValues.INKOMSTAVNARINGSVERKSAMHET_ID )
                    .version( 1 )
                    .avserFysiskPerson( PersonFixtures.createFysiskPerson() )
                    .build();
        }
        return INKOMST_AV_NARINGSVERKSAMHET;
    }

    public static InkomstAvKapital createInkomstAvKapital()
    {
        if ( INKOMST_AV_KAPITAL == null )
        {
            INKOMST_AV_KAPITAL = InkomstAvKapital.builder()
                    .id( CompleteFixtureIDValues.INKOMSTAVKAPITAL_ID )
                    .version( 1 )
                    .avserFysiskPerson( PersonFixtures.createFysiskPerson() )
                    .build();
        }
        return INKOMST_AV_KAPITAL;
    }
}
