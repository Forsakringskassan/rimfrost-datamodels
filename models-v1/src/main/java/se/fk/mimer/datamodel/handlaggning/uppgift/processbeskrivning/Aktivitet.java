package se.fk.mimer.datamodel.handlaggning.uppgift.processbeskrivning;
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
    private String aktivitetID;
    private String namn;
    private String beskrivning;

    public Aktivitet(String aktivitetID, String namn,String beskrivning)
    {
        this.aktivitetID = Objects.requireNonNull(aktivitetID, "aktivitetID can't be null");
        if(aktivitetID.isBlank())
        {
            throw new IllegalArgumentException("aktivitetID can't be blank");
        }
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
    }
}
