package se.fk.mimer.datamodel.produkt.sakfraga;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Sakfragetyp
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private BerattigadeSakfragetyper berattigadSakfragetyp;
    @NotNull
    private AnknytandeSakfragetyper anknytandeSakfragetyp;
    @NotNull
    private Sakfragetypkategorier sakfragetypkategori;
    @NotNull
    @NotEmpty
    private Collection<Produkt> tillhorProdukt;
    @NotNull
    private Collection<Ingang> initierasAvIngangar;
    private String beskrivning;

    public Optional<String> getBeskrivning()
    {
        return Optional.ofNullable( beskrivning );
    }
}
