package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.handlaggning.FSSAInformationstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class FSSAInformationstyp implements DataModel
{
    private UUID id;
    private int version;
    private FSSAInformationstyper fssaInfo;

    public FSSAInformationstyp(UUID id, int version, FSSAInformationstyper fssaInfo)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.fssaInfo = Objects.requireNonNull(fssaInfo, "fssaInfo can't be null");
    }
}
