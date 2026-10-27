package se.fk.mimer.datamodel.produkt.sakfraga;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Sakfragetyp implements DataModel
{
    private UUID id;
    private int version;
    private Sakfragetyper sakfragetyp;
    private Sakfragetypkategorier sakfragetypkategori;
    private Collection<Produkttyper> tillhorProdukt;
    private Collection<Ingangstyper> initierasAvIngangar;
    private String beskrivning;

    public Sakfragetyp( UUID id, int version, Sakfragetyper sakfragetyp, Sakfragetypkategorier sakfragetypkategori, Collection<Produkttyper> tillhorProdukt, Collection<Ingangstyper> initierasAvIngangar, String beskrivning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.sakfragetyp = Objects.requireNonNull(sakfragetyp, "sakfragetyp can't be null");
        this.sakfragetypkategori = Objects.requireNonNull(sakfragetypkategori, "sakfragetypkategori can't be null");
        this.tillhorProdukt = Objects.requireNonNull(tillhorProdukt, "tillhorProdukt can't be null");
        if(tillhorProdukt.isEmpty())
        {
            throw new IllegalArgumentException("tillhorProdukt can't be empty");
        }
        this.initierasAvIngangar = Objects.requireNonNull(initierasAvIngangar,"initierasAvIngangar can't be null");
        this.beskrivning = beskrivning;
    }

    public Optional<String> getBeskrivning()
    {
        return Optional.ofNullable( beskrivning );
    }
}
