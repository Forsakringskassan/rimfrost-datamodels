package se.fk.mimer.datamodel.inkomst.anstallning;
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
public class AvtaladLoneforman implements DataModel
{
    private UUID id;
    private int version;
    private AvtaladLoneformanstyp typAvLoneforman;
    private Anstallning gallerForAnstallning;

    public AvtaladLoneforman(UUID id, int version, AvtaladLoneformanstyp typAvLoneforman, Anstallning gallerForAnstallning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.typAvLoneforman = Objects.requireNonNull(typAvLoneforman, "typAvLoneforman can't be null");
        this.gallerForAnstallning = Objects.requireNonNull(gallerForAnstallning, "gallerForAnstallning can't be null");
    }
}
