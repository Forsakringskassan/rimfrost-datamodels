package se.fk.mimer.datamodel.organisation;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.organisation.JuridiskFormkodKoder;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class JuridiskFormkod implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private JuridiskFormkodKoder kod;

    public JuridiskFormkod( @NonNull UUID id, int version, @NonNull JuridiskFormkodKoder kod )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.kod = Objects.requireNonNull( kod, "kod can't be null" );
    }
}
