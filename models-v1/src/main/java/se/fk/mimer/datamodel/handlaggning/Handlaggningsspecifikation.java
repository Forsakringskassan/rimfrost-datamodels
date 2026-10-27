package se.fk.mimer.datamodel.handlaggning;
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
    private String id;
    private String bpmnUrl;
    private String namn;
    private String beskrivning;
    private Collection<Uppgiftsspecifikation> anvanderUppgiftsspecifikationer;

    public Optional<Collection<Uppgiftsspecifikation>> getAnvanderUppgiftsspecifikationer()
    {
        return Optional.ofNullable( anvanderUppgiftsspecifikationer );
    }

    public Handlaggningsspecifikation(String id,String bpmnUrl, String namn,String beskrivning, Collection<Uppgiftsspecifikation> anvanderUppgiftsspecifikationer)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if(id.isBlank())
        {
            throw new IllegalArgumentException("id can't be blank");
        }
        this.bpmnUrl = Objects.requireNonNull(bpmnUrl, "bpmnUrl can't be null");
        if(bpmnUrl.isBlank())
        {
            throw new IllegalArgumentException("bpmnUrl can't be blank");
        }
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        if(beskrivning.isBlank())
        {
            throw new IllegalArgumentException("beskrivning can't be blank");
        }
        this.anvanderUppgiftsspecifikationer = anvanderUppgiftsspecifikationer;
    }
}
