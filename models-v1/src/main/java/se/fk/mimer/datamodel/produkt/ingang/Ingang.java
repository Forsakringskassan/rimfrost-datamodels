package se.fk.mimer.datamodel.produkt.ingang;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;

import java.util.Collection;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Ingang
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private Ingangstyper ingangstyp;
    @NotNull
    @NotEmpty
    private Collection<Produkt> tillhorProdukt;
    @NotNull
    @NotBlank
    private String beskrivning;
}
