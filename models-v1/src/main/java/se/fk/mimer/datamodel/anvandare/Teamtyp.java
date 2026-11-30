package se.fk.mimer.datamodel.anvandare;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.Teamtyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Teamtyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Teamtyper teamtyp;

    public Teamtyp( @NonNull UUID id, int version, @NonNull Teamtyper teamtyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.teamtyp = Objects.requireNonNull( teamtyp, "teamtyp can't be null" );
    }
}
