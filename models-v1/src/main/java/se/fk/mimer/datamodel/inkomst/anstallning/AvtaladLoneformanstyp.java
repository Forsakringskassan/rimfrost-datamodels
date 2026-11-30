package se.fk.mimer.datamodel.inkomst.anstallning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.inkomst.Loneformaner;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class AvtaladLoneformanstyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Loneformaner loneforman;

    public AvtaladLoneformanstyp( @NonNull UUID id, int version, @NonNull Loneformaner loneforman )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.loneforman = Objects.requireNonNull( loneforman, "loneforman can't be null" );
    }
}
