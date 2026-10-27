package se.fk.mimer.datamodel.inkomst.anstallning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.inkomst.Loneformaner;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class AvtaladLoneformanstyp implements DataModel
{
    private UUID id;
    private int version;
    private Loneformaner loneforman;

    public AvtaladLoneformanstyp(UUID id, int version, Loneformaner loneforman)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.version = Objects.requireNonNull( version, "version can't be null" );
       this.loneforman = Objects.requireNonNull(loneforman, "loneforman can't be null");
    }
}
