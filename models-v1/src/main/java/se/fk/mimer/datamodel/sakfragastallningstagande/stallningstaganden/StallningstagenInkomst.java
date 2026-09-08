package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.StallningstagnaInkomsttyper;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class StallningstagenInkomst extends StallningstagandeIHandlaggningen
{
    private StallningstagnaInkomsttyper bedomdInkomstTyp;
    private Double bedomdInkomstBelopp;
    private ZonedDateTime bedomdInkomstDatum;
    private ZonedDateTime bedomdInkomstFrom;
    private ZonedDateTime bedomdInkomstTom;
    private Periodisering periodisering;
    private Collection<Inkomst> avserInkomst;

    public StallningstagenInkomst(StallningstagnaInkomsttyper bedomdInkomstTyp, Double bedomdInkomstBelopp, ZonedDateTime bedomdInkomstDatum, ZonedDateTime bedomdInkomstFrom, ZonedDateTime bedomdInkomstTom, Periodisering periodisering, Collection<Inkomst> avserInkomst)
    {
        this.bedomdInkomstTyp = Objects.requireNonNull(bedomdInkomstTyp, "bedomdInkomstTyp can't be null");
        this.bedomdInkomstBelopp = Objects.requireNonNull(bedomdInkomstBelopp, "bedomdInkomstBelopp can't be null");
        this.bedomdInkomstDatum = Objects.requireNonNull(bedomdInkomstDatum, "bedomdInkomstDatum can't be null");
        this.bedomdInkomstFrom = Objects.requireNonNull(bedomdInkomstFrom, "bedomdInkomstFrom can't be null");
        this.bedomdInkomstTom = Objects.requireNonNull(bedomdInkomstTom, "bedomdInkomstTom can't be null");
        this.periodisering = Objects.requireNonNull(periodisering, "periodisering can't be null");
        this.avserInkomst = Objects.requireNonNull(avserInkomst, "avserInkomst can't be null");
    }
}
