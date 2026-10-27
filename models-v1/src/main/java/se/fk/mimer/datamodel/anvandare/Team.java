package se.fk.mimer.datamodel.anvandare;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Team implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private Teamtyp teamtyp;
    private Organisationsenhet tillhorOrganisationsenhet;
    private UUID kontaktAnvandare;

    public Optional<String> getNamn()
    {
        return Optional.ofNullable( namn );
    }

    public Team(UUID id, int version, String namn, Teamtyp teamtyp, Organisationsenhet tillhorOrganisationsenhet, UUID kontaktAnvandare)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.namn = namn;
        this.teamtyp = Objects.requireNonNull(teamtyp, "teamtyp can't be null");
        this.tillhorOrganisationsenhet = Objects.requireNonNull(tillhorOrganisationsenhet, "tillhorOrganisationsenhet can't be null");
        this.kontaktAnvandare = Objects.requireNonNull(kontaktAnvandare, "kontaktAnvandare can't be null");
    }
}
