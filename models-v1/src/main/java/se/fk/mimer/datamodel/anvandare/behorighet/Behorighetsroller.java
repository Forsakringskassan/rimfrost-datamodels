package se.fk.mimer.datamodel.anvandare.behorighet;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.behorighet.Behorighetsrolltyper;

import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsroller implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Behorighetsrolltyper behorighetsrolltyp;

    public Behorighetsroller( @NonNull UUID id, int version, @NonNull Behorighetsrolltyper behorighetsroll )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.behorighetsrolltyp = Objects.requireNonNull( behorighetsroll, "behorighetsroll can't be blank" );
    }
}
