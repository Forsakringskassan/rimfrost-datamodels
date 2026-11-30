package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Stallningstagande implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private String beskrivning;
    @NonNull
    private Stallningstagandetyper stallningstagandetyp;

    public Stallningstagande( @NonNull UUID id, int version, @NonNull String beskrivning,
                              @NonNull Stallningstagandetyper stallningstagandetyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
        if( beskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "beskrivning can't be blank" );
        }
        this.stallningstagandetyp = Objects.requireNonNull( stallningstagandetyp, "stallningstagandetyp can't be " +
                "null" );
    }
}
