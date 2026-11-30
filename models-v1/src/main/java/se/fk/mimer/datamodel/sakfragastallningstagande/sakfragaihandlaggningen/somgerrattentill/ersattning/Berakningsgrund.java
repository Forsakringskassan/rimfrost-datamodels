package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder;

import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Berakningsgrund implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Berakningsgrunder berakningsgrunder;
    private String varde;


    public Berakningsgrund( @NonNull UUID id, int version, @NonNull Berakningsgrunder berakningsgrunder, String varde )
    {
        this( id, version, berakningsgrunder );
        this.varde = varde;
    }

    public Berakningsgrund( @NonNull UUID id, int version, @NonNull Berakningsgrunder berakningsgrunder )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.berakningsgrunder = Objects.requireNonNull( berakningsgrunder, "berakningsgrunder can't be null" );
        this.varde = berakningsgrunder.getKod();
    }
}
