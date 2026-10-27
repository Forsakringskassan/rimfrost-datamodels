package se.fk.mimer.datamodel.anvandare.behorighet;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsroll implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;
    private Behorighetsroller behorighetsroller;
    private Behorighetsgrupper tillhorBehorighetsgrupp;

    public Optional<Behorighetsgrupper> getTillhorBehorighetsgrupp()
    {
        return Optional.ofNullable( tillhorBehorighetsgrupp );
    }

    public Behorighetsroll(UUID id, int version, String namn, String beskrivning,  Behorighetsroller behorighetsroll, Behorighetsgrupper tillhorBehorighetsgrupp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        this.behorighetsroller = Objects.requireNonNull(behorighetsroll, "behorighetsroll can't be null");
        this.tillhorBehorighetsgrupp = tillhorBehorighetsgrupp;
    }
}
