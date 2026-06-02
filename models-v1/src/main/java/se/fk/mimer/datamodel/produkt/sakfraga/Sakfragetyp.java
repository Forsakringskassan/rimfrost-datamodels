package se.fk.mimer.datamodel.produkt.sakfraga;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.referensdata.forman.AnknytandeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.BerattigadeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Sakfragetyp
{
    private UUID id;
    private int version;
    private BerattigadeSakfragetyper berattigadSakfragetyp;
    private AnknytandeSakfragetyper anknytandeSakfragetyp;
    private Sakfragetypkategorier sakfragetypkategori;
    private Collection<Produkt> tillhorProdukt;
    private Collection<Ingang> initierasAvIngangar;
    private String beskrivning;

    public Sakfragetyp(UUID id, int version, BerattigadeSakfragetyper berattigadSakfragetyp, AnknytandeSakfragetyper anknytandeSakfragetyp, Sakfragetypkategorier sakfragetypkategori, Collection<Produkt> tillhorProdukt, Collection<Ingang> initierasAvIngangar, String beskrivning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.berattigadSakfragetyp = Objects.requireNonNull(berattigadSakfragetyp, "berattigadSakfragetyp can't be null");
        this.anknytandeSakfragetyp = Objects.requireNonNull(anknytandeSakfragetyp, "anknytandeSakfragetyp can't be null");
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
