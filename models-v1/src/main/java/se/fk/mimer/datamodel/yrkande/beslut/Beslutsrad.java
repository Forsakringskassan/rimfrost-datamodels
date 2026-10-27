package se.fk.mimer.datamodel.yrkande.beslut;
import se.fk.mimer.datamodel.DataModel;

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
public class Beslutsrad implements DataModel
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
        this.beslutsutfallstyp = Objects.requireNonNull(beslutsutfallstyp, "beslutsutfallstyp can't be null");
        this.avslutstyp = Objects.requireNonNull(avslutstyp, "avslutstyp can't be null");
    }

    public Optional<Beslutstyp> getBeslutstyp()
    {
        return Optional.ofNullable( beslutstyp );
    }
}
