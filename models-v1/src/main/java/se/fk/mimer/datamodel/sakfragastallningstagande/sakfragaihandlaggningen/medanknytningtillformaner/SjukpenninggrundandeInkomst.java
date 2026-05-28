package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

import java.time.ZonedDateTime;
import java.util.Collection;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class SjukpenninggrundandeInkomst extends SakfragaIHandlaggningen
{
    @NotNull
    private SFBInkomsttyp SFBInkomstTyp;
    @NotNull
    private Double SFBInkomstBelopp;
    @NotNull
    private ZonedDateTime SFBInkomstDatum;
    @NotNull
    private ZonedDateTime SFBInkomstFrom;
    @NotNull
    private ZonedDateTime SFBInkomstTom;
    @NotNull
    private Periodisering periodisering;
    @NotNull
    private Collection<Inkomst> avserInkomst;
}
