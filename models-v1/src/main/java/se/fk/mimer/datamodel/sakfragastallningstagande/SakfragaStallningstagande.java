package se.fk.mimer.datamodel.sakfragastallningstagande;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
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
import java.util.Optional;
import java.util.UUID;

@Setter
@Getter
@SuperBuilder
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION
)
@JsonSubTypes( {
        @JsonSubTypes.Type( value = Ersattning.class, name = "ersattning" ),
        @JsonSubTypes.Type( value = RattenTillPeriod.class, name = "rattenTillPeriod" ),
        @JsonSubTypes.Type( value = Bidragssparr.class, name = "bidragssparr" ),
        @JsonSubTypes.Type( value = Betalningsbelopp.class, name = "betalningsbelopp" ),
        @JsonSubTypes.Type( value = SjukpenninggrundandeInkomst.class, name = "sjukpenninggrundandeInkomst" ),
        @JsonSubTypes.Type( value = StallningstagenKostnad.class, name = "stallningstagandenKostnad" ),
        @JsonSubTypes.Type( value = StallningstagenInkomst.class, name = "stallningstagenInkomst" ),
        @JsonSubTypes.Type( value = StallningstagenBosattningOchEllerArbeteISverige.class, name =
                "stallningstagenBosattningOchEllerArbeteISverige" ),
        @JsonSubTypes.Type( value =
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class,
                name = "stallningstagenKvalificeringForVissaBosattningsbaseradeFormaner" ),
        @JsonSubTypes.Type( value =
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class,
                name = "stallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner" )
} )
public abstract class SakfragaStallningstagande
{
    private UUID id;
    private int version;
    private ZonedDateTime from;
    private ZonedDateTime tom;
    private Yrkandestatus yrkandestatus;
    private Collection<Persontyp> avserPersontyper;
    private UUID faststallsForYrkande;
    private Collection<Regel> godkandRegler;
    private Collection<Regel> avslagPaGrundAvRegler;

    public SakfragaStallningstagande(UUID id, int version, ZonedDateTime from,ZonedDateTime tom, Yrkandestatus yrkandestatus,Collection<Persontyp> avserPersontyper, UUID faststallsForYrkande, Collection<Regel> godkandRegler, Collection<Regel> avslagPaGrundAvRegler)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.from = Objects.requireNonNull(from, "from can't be null");
        this.tom = tom;
        this.yrkandestatus = Objects.requireNonNull(yrkandestatus, "yrkandestatus can't be null");
        this.avserPersontyper = Objects.requireNonNull(avserPersontyper, "avserPersontyper can't be null");
        this.faststallsForYrkande = Objects.requireNonNull(faststallsForYrkande, "faststallsForYrkande can't be null");
        this.godkandRegler = Objects.requireNonNull(godkandRegler, "godkandRegler can't be null");
        this.avslagPaGrundAvRegler = Objects.requireNonNull(avslagPaGrundAvRegler, "avslagPaGrundAvRegler can't be null");
    }

    protected SakfragaStallningstagande() {
    }

    public Optional<ZonedDateTime> getTom()
    {
        return Optional.ofNullable( tom );
    }
}
