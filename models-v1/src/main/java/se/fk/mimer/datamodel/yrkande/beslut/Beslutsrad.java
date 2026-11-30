package se.fk.mimer.datamodel.yrkande.beslut;
import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private List<UUID> avserSakfragaStallningstaganden;
    @NonNull
    private Beslutstyp beslutstyp;
    private Beslutsutfallstyp beslutsutfallstyp;
    private Avslutstyp avslutstyp;

    public Beslutsrad( @NonNull UUID id, int version,@NonNull List<UUID> avserSakfragaStallningstaganden, @NonNull Beslutstyp beslutstyp, Beslutsutfallstyp beslutsutfallstyp, Avslutstyp avslutstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avserSakfragaStallningstaganden = Objects.requireNonNull(avserSakfragaStallningstaganden, "avserSakfragaStallningstaganden can't be null");
        this.beslutstyp = Objects.requireNonNull( beslutstyp, "beslutstyp can't be null" );
        this.beslutsutfallstyp = beslutsutfallstyp;
        this.avslutstyp = avslutstyp;
    }

    public Optional<Beslutsutfallstyp> getBeslutsutfallstyp()
    {
        return Optional.ofNullable( beslutsutfallstyp );
    }

    public Optional<Avslutstyp> getAvslutstyp()
    {
        return Optional.ofNullable( avslutstyp );
    }
}
