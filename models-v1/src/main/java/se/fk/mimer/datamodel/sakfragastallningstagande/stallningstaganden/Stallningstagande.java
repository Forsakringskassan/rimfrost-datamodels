package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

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
public class Stallningstagande
{
    private UUID id;
    private int version;
    private String beskrivning;
    private Stallningstagandetyp stallningstagandetyp;

    public Stallningstagande(UUID id, int version, String beskrivning, Stallningstagandetyp stallningstagandetyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        if(beskrivning.isBlank())
        {
            throw new IllegalArgumentException("beskrivning can't be blank");
        }
        this.stallningstagandetyp = Objects.requireNonNull(stallningstagandetyp, "stallningstagandetyp can't be null");
    }
}
