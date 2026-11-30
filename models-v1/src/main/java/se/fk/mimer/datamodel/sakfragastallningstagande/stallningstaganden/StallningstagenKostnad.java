package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Getter;
import lombok.NonNull;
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
    @NonNull
    private StallningstagnaKostnadstyper bedomdIKostnadTyp;
    @NonNull
    private Double bedomdKonstnadBelopp;
    @NonNull
    private ZonedDateTime bedomdKostnadDatum;
    @NonNull
    private ZonedDateTime bedomdKostnadFrom;
    @NonNull
    private ZonedDateTime bedomdKostnadTom;
    @NonNull
    private Periodisering periodisering;

    public StallningstagenKostnad( @NonNull StallningstagnaKostnadstyper bedomdIKostnadTyp,
                                   @NonNull Double bedomdKonstnadBelopp,
                                   @NonNull ZonedDateTime bedomdKostnadDatum, @NonNull ZonedDateTime bedomdKostnadFrom,
                                   @NonNull ZonedDateTime bedomdKostnadTom, @NonNull Periodisering periodisering )
    {
        this.bedomdIKostnadTyp = Objects.requireNonNull( bedomdIKostnadTyp, "bedomdIKostnadTyp can't be null" );
        this.bedomdKonstnadBelopp = Objects.requireNonNull( bedomdKonstnadBelopp, "bedomdKonstnadBelopp can't be " +
                "null" );
        this.bedomdKostnadDatum = Objects.requireNonNull( bedomdKostnadDatum, "bedomdKostnadDatum can't be null" );
        this.bedomdKostnadFrom = Objects.requireNonNull( bedomdKostnadFrom, "bedomdKostnadFrom can't be null" );
        this.bedomdKostnadTom = Objects.requireNonNull( bedomdKostnadTom, "bedomdKostnadTom can't be null" );
        this.periodisering = Objects.requireNonNull( periodisering, "periodisering can't be null" );
    }
}
