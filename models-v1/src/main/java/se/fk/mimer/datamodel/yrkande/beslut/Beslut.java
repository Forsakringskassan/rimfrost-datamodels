package se.fk.mimer.datamodel.yrkande.beslut;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beslut
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private ZonedDateTime beslutsDatum;
    @NotNull
    private IDTyp beslutsfattare;
    @NotNull
    @NotEmpty
    private List<Beslutsrad> beslutsrader;

    public Beslutsrad addBeslutsrad( UUID id, int version,
                                     Collection<SakfragaStallningstagande> avserSakfragastallningstaganden )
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
