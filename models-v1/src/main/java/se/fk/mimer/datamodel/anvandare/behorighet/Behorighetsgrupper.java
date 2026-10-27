package se.fk.mimer.datamodel.anvandare.behorighet;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsgrupper implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;

    public Behorighetsgrupper(UUID id, int version, String namn, String beskrivning)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.version = version;
       if(version < 1)
       {
           throw new IllegalArgumentException("version can't be less than 1");
       }
       this.namn = Objects.requireNonNull(namn, "namn can't be null");
       if(namn.isBlank())
       {
           throw new IllegalArgumentException("namn can't be blank");
       }
       this.beskrivning = Objects.requireNonNull(beskrivning,"beskrivning can't be null");
    }
}
