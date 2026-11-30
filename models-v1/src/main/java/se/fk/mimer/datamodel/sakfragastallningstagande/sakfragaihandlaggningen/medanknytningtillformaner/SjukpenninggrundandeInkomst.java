package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner;

import lombok.Getter;
import lombok.NonNull;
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
@SuperBuilder( toBuilder = true )
public class SjukpenninggrundandeInkomst extends SakfragaIHandlaggningen
{
    @NonNull
    private SFBInkomsttyp sfbInkomsttyp;
    @NonNull
    private Double sfbInkomstBelopp;
    @NonNull
    private ZonedDateTime sfbInkomstDatum;
    @NonNull
    private ZonedDateTime sfbInkomstFrom;
    @NonNull
    private ZonedDateTime sfbInkomstTom;
    @NonNull
    private Periodisering periodisering;
    @NonNull
    private Collection<Inkomst> avserInkomst;

    public SjukpenninggrundandeInkomst( @NonNull SFBInkomsttyp sfbInkomsttyp, @NonNull Double sfbInkomstBelopp,
                                        @NonNull ZonedDateTime sfbInkomstDatum, @NonNull ZonedDateTime sfbInkomstFrom,
                                        @NonNull ZonedDateTime sfbInkomstTom, @NonNull Periodisering periodisering,
                                        @NonNull Collection<Inkomst> avserInkomst )
    {
        this.sfbInkomsttyp = Objects.requireNonNull( sfbInkomsttyp, "sfbInkomstTyp can't be null" );
        this.sfbInkomstBelopp = Objects.requireNonNull( sfbInkomstBelopp, "sfbInkomstBelopp can't be null" );
        this.sfbInkomstDatum = Objects.requireNonNull( sfbInkomstDatum, "sfbInkomstDatum can't be null" );
        this.sfbInkomstFrom = Objects.requireNonNull( sfbInkomstFrom, "sfbInkomstFrom can't be null" );
        this.sfbInkomstTom = Objects.requireNonNull( sfbInkomstTom, "sfbInkomstTom can't be null" );
        this.periodisering = Objects.requireNonNull( periodisering, "periodisering can't be null" );
        this.avserInkomst = Objects.requireNonNull( avserInkomst, "avserInkomst can't be null" );
    }
}
