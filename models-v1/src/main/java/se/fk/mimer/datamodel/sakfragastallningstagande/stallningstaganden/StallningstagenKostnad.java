package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.StallningstagnaKostnadstyper;

import java.time.ZonedDateTime;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class StallningstagenKostnad extends StallningstagandeIHandlaggningen
{
    private StallningstagnaKostnadstyper bedomdIKostnadTyp;
    private Double bedomdKonstnadBelopp;
    private ZonedDateTime bedomdKostnadDatum;
    private ZonedDateTime bedomdKostnadFrom;
    private ZonedDateTime bedomdKostnadTom;
    private Periodisering periodisering;

    public StallningstagenKostnad(StallningstagnaKostnadstyper bedomdIKostnadTyp,Double bedomdKonstnadBelopp, ZonedDateTime bedomdKostnadDatum, ZonedDateTime bedomdKostnadFrom, ZonedDateTime bedomdKostnadTom, Periodisering periodisering)
    {
      this.bedomdIKostnadTyp  = Objects.requireNonNull(bedomdIKostnadTyp, "bedomdIKostnadTyp can't be null");
      this.bedomdKonstnadBelopp  = Objects.requireNonNull(bedomdKonstnadBelopp, "bedomdKonstnadBelopp can't be null");
      this.bedomdKostnadDatum  = Objects.requireNonNull(bedomdKostnadDatum, "bedomdKostnadDatum can't be null");
      this.bedomdKostnadFrom  = Objects.requireNonNull(bedomdKostnadFrom, "bedomdKostnadFrom can't be null");
      this.bedomdKostnadTom  = Objects.requireNonNull(bedomdKostnadTom, "bedomdKostnadTom can't be null");
      this.periodisering  = Objects.requireNonNull(periodisering, "periodisering can't be null");
    }
}
