package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Informationsobjekt implements DataModel
{
    @NonNull
    private String id;
    private int version;

    public Informationsobjekt( @NonNull String id, int version )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( id.isBlank() )
        {
            throw new IllegalArgumentException( "id can't be blank" );
        }
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
    }
}
