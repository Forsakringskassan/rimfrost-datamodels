package se.fk.mimer.datamodel.handlaggning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsspecifikation;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

@Jacksonized
@Getter
@Setter
@Builder
public class Handlaggningsspecifikation implements DataModel
{
    @NonNull
    private String id;
    @NonNull
    private String bpmnUrl;
    @NonNull
    private String namn;
    @NonNull
    private String beskrivning;
    @NonNull
    private Collection<Uppgiftsspecifikation> anvanderUppgiftsspecifikationer;

    public Handlaggningsspecifikation( @NonNull String id, @NonNull String bpmnUrl, @NonNull String namn,
                                       @NonNull String beskrivning,
                                       @NonNull Collection<Uppgiftsspecifikation> anvanderUppgiftsspecifikationer )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( id.isBlank() )
        {
            throw new IllegalArgumentException( "id can't be blank" );
        }
        this.bpmnUrl = Objects.requireNonNull( bpmnUrl, "bpmnUrl can't be null" );
        if( bpmnUrl.isBlank() )
        {
            throw new IllegalArgumentException( "bpmnUrl can't be blank" );
        }
        this.namn = Objects.requireNonNull( namn, "namn can't be null" );
        if( namn.isBlank() )
        {
            throw new IllegalArgumentException( "namn can't be blank" );
        }
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
        if( beskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "beskrivning can't be blank" );
        }
        this.anvanderUppgiftsspecifikationer = Objects.requireNonNull( anvanderUppgiftsspecifikationer,
                "anvanderUppgiftsspecifikationer can't be null" );
    }
}
