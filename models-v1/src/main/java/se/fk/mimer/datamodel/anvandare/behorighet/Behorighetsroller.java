package se.fk.mimer.datamodel.anvandare.behorighet;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.behorighet.Behorighetsrolltyper;

import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsroller implements DataModel
{
    private UUID id;
    private int version;
    private Behorighetsrolltyper behorighetsrolltyp;

    public Behorighetsroller(UUID id, int version, Behorighetsrolltyper behorighetsroll)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.behorighetsrolltyp = Objects.requireNonNull(behorighetsroll, "behorighetsroll can't be blank");
    }
}
