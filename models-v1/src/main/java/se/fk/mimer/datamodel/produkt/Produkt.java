package se.fk.mimer.datamodel.produkt;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Produkt implements DataModel
{
    private UUID id;
    private int version;
    private Produkttyper produkttyp;
    private String produktnamn;
    private String beskrivning;
    private Organisationsenhet tillhorOrganisationsenhet;

    public Produkt(UUID id, int version, Produkttyper produkttyp, String produktnamn, String beskrivning, Organisationsenhet tillhorOrganisationsenhet)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version =version;
        this.produkttyp = Objects.requireNonNull(produkttyp, "produkttyp can't be null");
        this.produktnamn = Objects.requireNonNull(produktnamn, "produktnamn can't be null");
        if(produktnamn.isBlank())
        {
            throw new IllegalArgumentException("produktnamn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        if(beskrivning.isBlank())
        {
            throw new IllegalArgumentException("beskrivning can't be blank");
        }
        this.tillhorOrganisationsenhet = Objects.requireNonNull(tillhorOrganisationsenhet, "tillhorOrganisationsenhet can't be null");
    }
}
