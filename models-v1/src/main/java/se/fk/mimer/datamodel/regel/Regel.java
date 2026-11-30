package se.fk.mimer.datamodel.regel;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Regel implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private UUID regelIdFKVERA;
    @NonNull
    private String beskrivning;
    @NonNull
    private String avslagstext;
    @NonNull
    private String referensTillFordjupadRegeltolkning;
    @NonNull
    private Collection<Lagrum> lagrum;

    public Regel( @NonNull UUID id, int version, @NonNull UUID regelIdFKVERA, @NonNull String beskrivning,
                  @NonNull String avslagstext, @NonNull String referensTillFordjupadRegeltolkning,
                  @NonNull Collection<Lagrum> lagrum )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.version = version;
        this.regelIdFKVERA = Objects.requireNonNull( regelIdFKVERA, "regelIdFKVERA can't be null" );
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
        this.avslagstext = Objects.requireNonNull( avslagstext, "avslagstext can't be null" );
        this.referensTillFordjupadRegeltolkning = Objects.requireNonNull( referensTillFordjupadRegeltolkning,
                "referensTillFordjupadRegeltolkning can't be null" );
        this.lagrum = Objects.requireNonNull( lagrum, "lagrum can't be null" );
        if( lagrum.isEmpty() )
        {
            throw new IllegalArgumentException( "lagrum can't be empty" );
        }
    }
}
