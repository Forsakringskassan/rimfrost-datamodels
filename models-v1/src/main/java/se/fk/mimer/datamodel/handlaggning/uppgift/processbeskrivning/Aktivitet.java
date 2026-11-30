package se.fk.mimer.datamodel.handlaggning.uppgift.processbeskrivning;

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
public class Aktivitet implements DataModel
{
    @NonNull
    private String aktivitetID;
    @NonNull
    private String namn;
    @NonNull
    private String beskrivning;

    public Aktivitet( @NonNull String aktivitetID, @NonNull String namn, @NonNull String beskrivning )
    {
        this.aktivitetID = Objects.requireNonNull( aktivitetID, "aktivitetID can't be null" );
        if( aktivitetID.isBlank() )
        {
            throw new IllegalArgumentException( "aktivitetID can't be blank" );
        }
        this.namn = Objects.requireNonNull( namn, "namn can't be null" );
        if( namn.isBlank() )
        {
            throw new IllegalArgumentException( "namn can't be blank" );
        }
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
    }
}
