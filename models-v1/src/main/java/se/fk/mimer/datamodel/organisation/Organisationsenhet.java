package se.fk.mimer.datamodel.organisation;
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
public class Organisationsenhet implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private String kod;
    private Organisationsenhet tillhorOrganisationsenhet;
    private Organisation tillhorOrganisation;

    Optional<Organisationsenhet> getTillhorOrganisationsenhet()
    {
        return Optional.ofNullable( tillhorOrganisationsenhet );
    }

    public Organisationsenhet(UUID id, int version, String namn, String kod, Organisationsenhet tillhorOrganisationsenhet ,Organisation tillhorOrganisation)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.kod = Objects.requireNonNull(kod, "kod can't be null");
        if(kod.isBlank())
        {
            throw new IllegalArgumentException("kod can't be blank");
        }
        this.tillhorOrganisationsenhet = tillhorOrganisationsenhet;
        this.tillhorOrganisation = Objects.requireNonNull(tillhorOrganisation, "kod can't be null");
    }
}
