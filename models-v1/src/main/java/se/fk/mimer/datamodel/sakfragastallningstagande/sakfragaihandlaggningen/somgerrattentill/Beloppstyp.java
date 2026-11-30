package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Beloppstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beloppstyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Beloppstyper beloppstyp;

    public Beloppstyp( @NonNull UUID id, int version, @NonNull Beloppstyper beloppstyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.beloppstyp = Objects.requireNonNull( beloppstyp, "beloppstyp can't be blank" );
    }
}
