package se.fk.mimer.datamodel.organisation;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsFormkoder;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class OrganisationsForm implements DataModel
{
    private UUID id;
    private int version;
    private OrganisationsFormkoder kod;
    public OrganisationsForm(UUID id, int version, OrganisationsFormkoder kod)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.kod = Objects.requireNonNull(kod, "kod can't be null");
    }
}
