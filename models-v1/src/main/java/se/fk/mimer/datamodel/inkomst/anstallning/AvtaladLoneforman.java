package se.fk.mimer.datamodel.inkomst.anstallning;

import java.util.Objects;
import java.util.UUID;

public class AvtaladLoneforman
{
    private UUID id;
    private int version;
    private AvtaladLoneformanstyp typAvLoneforman;
    private Anstallning gallerForAnstallning;

    public AvtaladLoneforman(UUID id, AvtaladLoneformanstyp typAvLoneforman,  Anstallning gallerForAnstallning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.typAvLoneforman = Objects.requireNonNull(typAvLoneforman, "typAvLoneforman can't be null");
        this.gallerForAnstallning = Objects.requireNonNull(gallerForAnstallning, "gallerForAnstallning can't be null");
    }
}
