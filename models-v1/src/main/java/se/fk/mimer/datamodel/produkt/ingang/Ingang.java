package se.fk.mimer.datamodel.produkt.ingang;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;

import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Ingang implements DataModel
{
    private UUID id;
    private int version;
    private Ingangstyper ingangstyp;
    private Collection<Produkt> tillhorProdukt;
    private String beskrivning;

    public Ingang(UUID id, int version, Ingangstyper ingangstyp, Collection<Produkt> tillhorProdukt, String beskrivning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.ingangstyp = Objects.requireNonNull(ingangstyp, "ingangstyp can't be null");
        this.tillhorProdukt = Objects.requireNonNull(tillhorProdukt, "tillhorProdukt can't be null");
        if(tillhorProdukt.isEmpty())
        {
            throw new IllegalArgumentException("tillhorProdukt can't be empty");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning,"beskrivning can't be null");
        if(beskrivning.isBlank())
        {
            throw new IllegalArgumentException("beskrivning can't be blank");
        }
    }
}
