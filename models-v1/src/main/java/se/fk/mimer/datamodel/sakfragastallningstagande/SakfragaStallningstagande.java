package se.fk.mimer.datamodel.sakfragastallningstagande;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.DataModel;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.regel.Regel;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.Betalningsbelopp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SjukpenninggrundandeInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.RattenTillPeriod;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenBosattningOchEllerArbeteISverige;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKostnad;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.datamodel.yrkande.Yrkandestatus;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

@Setter
@Getter
@SuperBuilder( toBuilder = true )
@JsonSubTypes( {
        @JsonSubTypes.Type( value = Ersattning.class, name = "Ersattning" ),
        @JsonSubTypes.Type( value = RattenTillPeriod.class, name = "RattenTillPeriod" ),
        @JsonSubTypes.Type( value = Bidragssparr.class, name = "Bidragssparr" ),
        @JsonSubTypes.Type( value = Betalningsbelopp.class, name = "Betalningsbelopp" ),
        @JsonSubTypes.Type( value = SjukpenninggrundandeInkomst.class, name = "SjukpenninggrundandeInkomst" ),
        @JsonSubTypes.Type( value = StallningstagenKostnad.class, name = "StallningstagenKostnad" ),
        @JsonSubTypes.Type( value = StallningstagenInkomst.class, name = "StallningstagenInkomst" ),
        @JsonSubTypes.Type( value = StallningstagenBosattningOchEllerArbeteISverige.class, name =
                "StallningstagenBosattningOchEllerArbeteISverige" ),
        @JsonSubTypes.Type( value =
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class,
                name = "stallningstagenKvalificeringForVissaBosattningsbaseradeFormaner" ),
        @JsonSubTypes.Type( value =
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class,
                name = "stallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner" )
} )
public abstract class SakfragaStallningstagande implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private ZonedDateTime from;
    @NonNull
    private ZonedDateTime tom;
    @NonNull
    private Yrkandestatus yrkandestatus;
    @NonNull
    private Collection<Persontyp> avserPersontyper;
    @NonNull
    private UUID faststallsForYrkande;
    @NonNull
    private Collection<Regel> godkandRegler;
    @NonNull
    private Collection<Regel> avslagPaGrundAvRegler;

    public SakfragaStallningstagande( @NonNull UUID id, int version, @NonNull ZonedDateTime from,
                                      @NonNull ZonedDateTime tom, @NonNull Yrkandestatus yrkandestatus,
                                      @NonNull Collection<Persontyp> avserPersontyper,
                                      @NonNull UUID faststallsForYrkande, @NonNull Collection<Regel> godkandRegler,
                                      @NonNull Collection<Regel> avslagPaGrundAvRegler )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.from = Objects.requireNonNull( from, "from can't be null" );
        this.tom = Objects.requireNonNull( tom, "tom can't be null" );
        this.yrkandestatus = Objects.requireNonNull( yrkandestatus, "yrkandestatus can't be null" );
        this.avserPersontyper = Objects.requireNonNull( avserPersontyper, "avserPersontyper can't be null" );
        this.faststallsForYrkande = Objects.requireNonNull( faststallsForYrkande, "faststallsForYrkande can't be " +
                "null" );
        this.godkandRegler = Objects.requireNonNull( godkandRegler, "godkandRegler can't be null" );
        this.avslagPaGrundAvRegler = Objects.requireNonNull( avslagPaGrundAvRegler, "avslagPaGrundAvRegler can't be " +
                "null" );
    }

    protected SakfragaStallningstagande()
    {
    }
}
