package se.fk.mimer.datamodel.organisation;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class OrganisationsIdentitet implements DataModel
{
    private UUID id;
    private int version;
    private OrganisationsIdentitetsKoder kod;
    private String varde;

    public OrganisationsIdentitet(UUID id, int version, OrganisationsIdentitetsKoder kod, String varde)
    {
      this.id = Objects.requireNonNull(id, "id can't be null");
      this.version = version;
      this.kod = Objects.requireNonNull(kod, "kod can't be null");
      this.varde = Objects.requireNonNull(varde, "varde can't be null");
    }
}
