package se.fk.mimer.datamodel.anvandare.behorighet;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.Yrkesroller;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Yrkesroll implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Yrkesroller yrkesroll;

    public Yrkesroll( @NonNull UUID id, int version, @NonNull Yrkesroller yrkesroll )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.yrkesroll = Objects.requireNonNull( yrkesroll, "yrkesroll can't be null" );
    }
}
