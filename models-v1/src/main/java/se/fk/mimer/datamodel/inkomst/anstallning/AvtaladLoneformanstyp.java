package se.fk.mimer.datamodel.inkomst.anstallning;

import se.fk.mimer.datamodel.referensdata.inkomst.Loneformaner;

import java.util.Objects;
import java.util.UUID;

public class AvtaladLoneformanstyp
{
    private UUID id;
    private int version;
    private Loneformaner loneforman;

    public AvtaladLoneformanstyp(UUID id, Loneformaner loneforman)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.loneforman = Objects.requireNonNull(loneforman, "loneforman can't be null");
    }
}
