package se.fk.mimer.datamodel.yrkande.beslut;
import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Avslutstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Avslutstyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Avslutstyper avslutstyp;

    public Avslutstyp(@NonNull UUID id, int version, @NonNull Avslutstyper avslutstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avslutstyp = Objects.requireNonNull(avslutstyp,"avslutstyp can't be null");
    }
}
