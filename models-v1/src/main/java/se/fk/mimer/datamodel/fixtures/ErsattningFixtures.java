package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.referensdata.Periodisering;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Beloppstyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.Beloppstyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static se.fk.mimer.datamodel.fixtures.PersonFixtures.createPersontyp;
import static se.fk.mimer.datamodel.fixtures.SakfragaFixtures.createSakfragetyp;
import static se.fk.mimer.datamodel.fixtures.YrkandeFixtures.createYrkandestatus;

public class ErsattningFixtures
{
    public ErsattningFixtures()
    {
    }

    public static Beloppstyp createBeloppstyp()
    {
        return Beloppstyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .beloppstyp( Beloppstyper.GRUNDBELOPP )
                .build();
    }

    public static se.fk.mimer.datamodel.Periodisering createPeriodisering()
    {
        return se.fk.mimer.datamodel.Periodisering.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .periodisering( Periodisering.ENGANGS )
                .build();
    }

    public static Ersattning createErsattning()
    {
        return Ersattning.builder()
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
                .ersattningsBelopp( 100.0 )
                .beloppsTyp( createBeloppstyp() )
                .periodisering( createPeriodisering() )
                .omfattningProcent( 100 )
                .samordnasMedErsattningar( Collections.emptyList() )
                .berakningsgrunder( Collections.emptyList() )
                .build();
    }
}
