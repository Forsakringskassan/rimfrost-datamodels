package se.fk.mimer.datamodel.yrkande.beslut;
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
    private UUID id;
    private int version;
    private ZonedDateTime beslutsDatum;
    private IDTyp beslutsfattare;
    private List<Beslutsrad> beslutsrader;

    public Beslut(UUID id, int version, ZonedDateTime beslutsDatum, IDTyp beslutsfattare, List<Beslutsrad> beslutsrader)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.beslutsDatum = Objects.requireNonNull(beslutsDatum, "beslutsDatum can't be null");
        this.beslutsfattare = Objects.requireNonNull(beslutsfattare, "beslutsfattare can't be null");
        this.beslutsrader = Objects.requireNonNull(beslutsrader, "beslutsrader can't be null");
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
}
