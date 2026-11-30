package se.fk.mimer.datamodel.yrkande;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkanderollTyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.yrkande.beslut.Beslut;
import se.fk.mimer.datamodel.yrkande.roller.RollIYrkande;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Yrkande implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Collection<Beslut> avserBeslut;
    @NonNull
    private Collection<SakfragaStallningstagande> avserSakfragaStallningstagande;
    @NonNull
    private List<RollIYrkande> rollerIYrkandet;
    @NonNull
    private List<Handlaggning> hanterasIHandlaggningar;
    private Beslut avserBesvarAvBeslut;
    @NonNull
    private Yrkandestatus yrkandeStatus;
    @NonNull
    private Avsiktstyp avsikt;
    @NonNull
    private ZonedDateTime yrkandeDatum;
    @NonNull
    private Ingangstyper avserIngang;
    @NonNull
    private ZonedDateTime from;
    private ZonedDateTime tom;

    public Yrkande( @NonNull UUID id, int version, @NonNull Collection<Beslut> avserBeslut,
                    @NonNull Collection<SakfragaStallningstagande> avserSakfragaStallningstagande,
                    @NonNull List<RollIYrkande> rollerIYrkandet, @NonNull List<Handlaggning> hanterasIHandlaggningar,
                    Beslut avserBesvarAvBeslut, @NonNull Yrkandestatus yrkandeStatus, @NonNull Avsiktstyp avsikt,
                    @NonNull ZonedDateTime yrkandeDatum, @NonNull Ingangstyper avserIngang,
                    @NonNull ZonedDateTime from, ZonedDateTime tom )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.version = version;
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.avserBeslut = Objects.requireNonNull( avserBeslut, "avserBeslut can't be null" );
        this.avserSakfragaStallningstagande = Objects.requireNonNull( avserSakfragaStallningstagande,
                "avserSakfragaStallningstagande can't be null" );
        this.rollerIYrkandet = Objects.requireNonNull( rollerIYrkandet, "rollerIYrkandet can't be null" );
        this.hanterasIHandlaggningar = Objects.requireNonNull( hanterasIHandlaggningar, "hanterasIHandlaggningar " +
                "can't be null" );
        this.avserBesvarAvBeslut = avserBesvarAvBeslut;
        this.yrkandeStatus = Objects.requireNonNull( yrkandeStatus, "yrkandeStatus can't be null" );
        this.avsikt = Objects.requireNonNull( avsikt, "avsikt" );
        this.yrkandeDatum = Objects.requireNonNull( yrkandeDatum, "yrkandeDatum can't be null" );
        this.avserIngang = Objects.requireNonNull( avserIngang, "avserIngang can't be null" );
        this.from = Objects.requireNonNull( from, "from can't be null" );
        this.tom = tom;
    }

    public Optional<Beslut> getAvserBesvarAvBeslut()
    {
        return Optional.ofNullable( avserBesvarAvBeslut );
    }

    public Optional<ZonedDateTime> getTom()
    {
        return Optional.ofNullable( tom );
    }

    public Persontyp personenYrkandetAvser()
    {
        Optional<RollIYrkande> roll =
                rollerIYrkandet.stream().filter( f -> f.getYrkanderoll().getYrkanderollTyp().equals( YrkanderollTyper.BAS_DEN_SOM_SAKFRAGAN_AVSER ) ).findAny();
        return roll.map( RollIYrkande::getAvserPersontyp ).orElse( null );
    }
}
