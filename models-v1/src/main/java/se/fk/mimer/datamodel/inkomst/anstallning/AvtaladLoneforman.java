package se.fk.mimer.datamodel.inkomst.anstallning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class AvtaladLoneforman implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private AvtaladLoneformanstyp typAvLoneforman;
    @NonNull
    private Anstallning gallerForAnstallning;

    public AvtaladLoneforman( @NonNull UUID id, int version, @NonNull AvtaladLoneformanstyp typAvLoneforman,
                              @NonNull Anstallning gallerForAnstallning )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.typAvLoneforman = Objects.requireNonNull( typAvLoneforman, "typAvLoneforman can't be null" );
        this.gallerForAnstallning = Objects.requireNonNull( gallerForAnstallning, "gallerForAnstallning can't be " +
                "null" );
    }
}
