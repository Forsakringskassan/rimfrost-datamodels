package se.fk.mimer.datamodel.anvandare;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.Teamtyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Teamtyp implements DataModel
{
    private UUID id;
    private int version;
    private Teamtyper teamtyp;

    public Teamtyp(UUID id, int version, Teamtyper teamtyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.teamtyp = Objects.requireNonNull(teamtyp, "teamtyp can't be null");
    }
}
