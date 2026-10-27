package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.Uppgiftsstatus;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Uppgiftsstatustyp implements DataModel
{
    private UUID id;
    private int version;
    private Uppgiftsstatus uppgiftsstatus;

    public Uppgiftsstatustyp(UUID id, int version, Uppgiftsstatus uppgiftsstatus)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.uppgiftsstatus = Objects.requireNonNull(uppgiftsstatus, "uppgiftsstatus can't be null");
    }
}
