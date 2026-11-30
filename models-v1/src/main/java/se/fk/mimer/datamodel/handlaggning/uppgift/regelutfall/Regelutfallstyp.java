package se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.handlaggning.Regelutfallstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Regelutfallstyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Regelutfallstyper regelutfall;

    public Regelutfallstyp( @NonNull UUID id, int version, @NonNull Regelutfallstyper regelutfall )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.regelutfall = Objects.requireNonNull( regelutfall, "regelutfall can't be null" );
    }
}
