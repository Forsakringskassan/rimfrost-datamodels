package se.fk.mimer.datamodel.produkt;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;

import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Produkt
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private Produkttyper produkttyp;
    @NotNull
    @NotBlank
    private String produktnamn;
    @NotNull
    @NotBlank
    private String beskrivning;
    @NotNull
    private Organisationsenhet tillhorOrganisationsenhet;
}
