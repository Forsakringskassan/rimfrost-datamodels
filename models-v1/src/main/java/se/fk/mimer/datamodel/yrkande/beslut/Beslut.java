package se.fk.mimer.datamodel.yrkande.beslut;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beslut implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    private ZonedDateTime beslutsDatum;
    private IDTyp beslutsfattare;
    @NonNull
    private List<Beslutsrad> beslutsrader;

    public Beslut( @NonNull UUID id, int version, ZonedDateTime beslutsDatum, IDTyp beslutsfattare,
                   @NonNull List<Beslutsrad> beslutsrader )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.beslutsDatum = beslutsDatum;
        this.beslutsfattare = beslutsfattare;
        this.beslutsrader = Objects.requireNonNull( beslutsrader, "beslutsrader can't be null" );
    }

    public Beslutsrad addBeslutsrad( UUID id, int version, Collection<UUID> avserSakfragastallningstaganden )
    {
        Beslutsrad rad = Beslutsrad.builder()
                .id( id )
                .version( version )
                .avserSakfragaStallningstaganden( avserSakfragastallningstaganden.stream().toList() )
                .build();
        beslutsrader.add( rad );
        return rad;
    }

    public boolean removeBeslutsad( UUID id )
    {
        if( beslutsrader.isEmpty() )
        {
            return false;
        }
        Optional<Beslutsrad> toRemove = beslutsrader.stream()
                .filter( b -> b.getId().equals( id ) )
                .findFirst();
        if( toRemove.isPresent() )
        {
            beslutsrader.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public Collection<Beslutsrad> getBeslutsrader()
    {
        return List.copyOf( beslutsrader );
    }

    public Optional<ZonedDateTime> getBeslutsDatum()
    {
        return Optional.ofNullable( beslutsDatum );
    }

    public Optional<IDTyp> getBeslutsfattare()
    {
        return Optional.ofNullable( beslutsfattare );
    }
}
