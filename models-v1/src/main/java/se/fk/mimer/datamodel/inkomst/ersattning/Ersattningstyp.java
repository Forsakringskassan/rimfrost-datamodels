package se.fk.mimer.datamodel.inkomst.ersattning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Ersattningstyp implements DataModel
{
    private UUID id;
    private int version;
    private Ersattningstyper ersattningstyp;

    public Ersattningstyp(UUID id, int version, Ersattningstyper ersattningstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this. ersattningstyp = Objects.requireNonNull(ersattningstyp,"ersattningstyp can't be null");
    }
}
