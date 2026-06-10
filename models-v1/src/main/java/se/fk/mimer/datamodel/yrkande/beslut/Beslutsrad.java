package se.fk.mimer.datamodel.yrkande.beslut;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Beslutsrad
{
    private UUID id;
    private int version;
    private List<UUID> avserSakfragaStallningstaganden;
    private Beslutstyp beslutstyp;
    private Beslutsutfallstyp beslutsutfallstyp;
    private Avslutstyp avslutstyp;

    public Beslutsrad( UUID id, int version , List<UUID> avserSakfragaStallningstaganden, Beslutstyp beslutstyp, Beslutsutfallstyp beslutsutfallstyp, Avslutstyp avslutstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.avserSakfragaStallningstaganden = Objects.requireNonNull(avserSakfragaStallningstaganden, "avserSakfragaStallningstaganden can't be null");
        this.beslutstyp = beslutstyp;
        this.beslutsutfallstyp = beslutsutfallstyp;
        this.avslutstyp = avslutstyp;
    }

    public Optional<Beslutstyp> getBeslutstyp()
    {
        return Optional.ofNullable( beslutstyp );
    }
    public Optional<Beslutsutfallstyp> getBeslutsutfallstyp()
    {
        return Optional.ofNullable( beslutsutfallstyp );
    }
    public Optional<Avslutstyp> getAvslutstyp()
    {
        return Optional.ofNullable( avslutstyp );
    }
    public Collection<UUID> getAvserSakfragaStallningstaganden()
    {
        return List.copyOf( avserSakfragaStallningstaganden );
    }
}
