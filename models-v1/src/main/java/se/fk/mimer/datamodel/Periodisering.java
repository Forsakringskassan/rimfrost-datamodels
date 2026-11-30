package se.fk.mimer.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Periodisering implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private se.fk.mimer.datamodel.referensdata.Periodisering periodisering;

    public Periodisering( @NonNull UUID id, int version,
                          @NonNull se.fk.mimer.datamodel.referensdata.Periodisering periodisering )
    {
        this.id = Objects.requireNonNull( id, "id, can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.periodisering = Objects.requireNonNull( periodisering, "periodisering can't be null" );
    }
}
