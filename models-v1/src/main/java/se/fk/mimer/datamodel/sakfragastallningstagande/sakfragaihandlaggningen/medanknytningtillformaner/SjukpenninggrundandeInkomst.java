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
    private SFBInkomsttyp sfbInkomsttyp;
    private Double sfbInkomstBelopp;
    private ZonedDateTime sfbInkomstDatum;
    private ZonedDateTime sfbInkomstFrom;
    private ZonedDateTime sfbInkomstTom;
    private Periodisering periodisering;
    private Collection<Inkomst> avserInkomst;

    public SjukpenninggrundandeInkomst( SFBInkomsttyp sfbInkomsttyp, Double sfbInkomstBelopp, ZonedDateTime sfbInkomstDatum, ZonedDateTime sfbInkomstFrom, ZonedDateTime sfbInkomstTom, Periodisering periodisering, Collection<Inkomst> avserInkomst)
    {
        this.sfbInkomsttyp = Objects.requireNonNull( sfbInkomsttyp,"sfbInkomstTyp can't be null");
        this.sfbInkomstBelopp = Objects.requireNonNull( sfbInkomstBelopp,"sfbInkomstBelopp can't be null");
        this.sfbInkomstDatum = Objects.requireNonNull(sfbInkomstDatum,"sfbInkomstDatum can't be null");
        this.sfbInkomstFrom = Objects.requireNonNull(sfbInkomstFrom,"sfbInkomstFrom can't be null");
        this.sfbInkomstTom = Objects.requireNonNull(sfbInkomstTom,"sfbInkomstTom can't be null");
        this.periodisering = Objects.requireNonNull(periodisering,"periodisering can't be null");
        this.avserInkomst = Objects.requireNonNull(avserInkomst,"avserInkomst can't be null");
    }
}
