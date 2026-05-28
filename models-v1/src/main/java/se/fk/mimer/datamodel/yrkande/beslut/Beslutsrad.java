package se.fk.mimer.datamodel.yrkande.beslut;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beslutsrad
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private List<SakfragaStallningstagande> avserSakfragaStallningstaganden;
    private Beslutstyp beslutstyp;
    private Beslutsutfallstyp beslutsutfall;
    private Avslutstyp avslutstyp;

    public Optional<Beslutstyp> getBeslutstyp()
    {
        return Optional.ofNullable( beslutstyp );
    }
    public Optional<Beslutsutfallstyp> getBeslutsutfallstyp()
    {
        return Optional.ofNullable( beslutsutfall );
    }
    public Optional<Avslutstyp> getAvslutstyp()
    {
        return Optional.ofNullable( avslutstyp );
    }
    public Collection<SakfragaStallningstagande> getAvserSakfragaStallningstaganden()
    {
        return List.copyOf( avserSakfragaStallningstaganden );
    }
}
