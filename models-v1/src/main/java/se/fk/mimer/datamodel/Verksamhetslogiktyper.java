package se.fk.mimer.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.VerksamhetslogikBenamningar;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Verksamhetslogiktyper implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private VerksamhetslogikBenamningar verksamhetslogikBenamningar;

    public Verksamhetslogiktyper( @NonNull UUID id, int version,
                                  @NonNull VerksamhetslogikBenamningar verksamhetslogikBenamningar )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.verksamhetslogikBenamningar = Objects.requireNonNull( verksamhetslogikBenamningar, "verksamhetslogik " +
                "can't be null " );
    }
}
