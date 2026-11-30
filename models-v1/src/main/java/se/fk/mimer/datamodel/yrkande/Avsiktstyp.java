package se.fk.mimer.datamodel.yrkande;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.Avsiktstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Avsiktstyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Avsiktstyper avsiktstyp;

    public Avsiktstyp( @NonNull UUID id, int version, @NonNull Avsiktstyper avsiktstyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avsiktstyp = Objects.requireNonNull( avsiktstyp, "avsiktstyp can't be null" );
    }
}
