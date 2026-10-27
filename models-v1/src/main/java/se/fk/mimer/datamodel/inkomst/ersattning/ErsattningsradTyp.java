package se.fk.mimer.datamodel.inkomst.ersattning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningsradtyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class ErsattningsradTyp implements DataModel
{
    private UUID id;
    private int version;
    private Ersattningsradtyper ersattningsradTyp;

    public ErsattningsradTyp(UUID id, int version, Ersattningsradtyper ersattningsradTyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.ersattningsradTyp = Objects.requireNonNull(ersattningsradTyp,"ersattningsradTyp can't be null");
    }
}
