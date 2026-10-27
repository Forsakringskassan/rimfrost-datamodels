package se.fk.mimer.datamodel.organisation;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Organisation implements DataModel
{
    private UUID id;
    private int version;
    private OrganisationsForm organisationsFormkod;
    private JuridiskFormkod juridiskFormkod;
    private OrganisationsIdentitet organisationsIdentitetskod;

    public Organisation(UUID id, int version, OrganisationsForm organisationsFormkod, JuridiskFormkod juridiskFormkod, OrganisationsIdentitet organisationsIdentitetskod)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.organisationsFormkod = Objects.requireNonNull(organisationsFormkod, "organisationsFormkod can't be null");
        this.juridiskFormkod = Objects.requireNonNull(juridiskFormkod, "juridiskFormkod can't be null");
        this.organisationsIdentitetskod = Objects.requireNonNull(organisationsIdentitetskod, "organisationsIdentitetskod can't be null");
    }
}
