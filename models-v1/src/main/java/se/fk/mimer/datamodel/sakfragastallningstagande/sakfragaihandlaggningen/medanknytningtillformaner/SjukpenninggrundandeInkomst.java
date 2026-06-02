package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class SjukpenninggrundandeInkomst extends SakfragaIHandlaggningen
{
    private SFBInkomsttyp SFBInkomstTyp;
    private Double SFBInkomstBelopp;
    private ZonedDateTime SFBInkomstDatum;
    private ZonedDateTime SFBInkomstFrom;
    private ZonedDateTime SFBInkomstTom;
    private Periodisering periodisering;
    private Collection<Inkomst> avserInkomst;

    public SjukpenninggrundandeInkomst(SFBInkomsttyp SFBInkomstTyp,Double SFBInkomstBelopp, ZonedDateTime SFBInkomstDatum, ZonedDateTime SFBInkomstFrom, ZonedDateTime SFBInkomstTom, Periodisering periodisering, Collection<Inkomst> avserInkomst)
    {
        this.SFBInkomstTyp = Objects.requireNonNull(SFBInkomstTyp,"SFBInkomstTyp can't be null");
        this.SFBInkomstBelopp = Objects.requireNonNull(SFBInkomstBelopp,"SFBInkomstBelopp can't be null");
        this.SFBInkomstDatum = Objects.requireNonNull(SFBInkomstDatum,"SFBInkomstDatum can't be null");
        this.SFBInkomstFrom = Objects.requireNonNull(SFBInkomstFrom,"SFBInkomstFrom can't be null");
        this.SFBInkomstTom = Objects.requireNonNull(SFBInkomstTom,"SFBInkomstTom can't be null");
        this.periodisering = Objects.requireNonNull(periodisering,"periodisering can't be null");
        this.avserInkomst = Objects.requireNonNull(avserInkomst,"avserInkomst can't be null");
    }
}
