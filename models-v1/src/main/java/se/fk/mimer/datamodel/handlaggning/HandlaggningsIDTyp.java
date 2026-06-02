package se.fk.mimer.datamodel.handlaggning;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.handlaggning.HandlaggningsIDTyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class HandlaggningsIDTyp
{
    private UUID id;
    private int version;
    private HandlaggningsIDTyper beloppstyp;

    public HandlaggningsIDTyp(UUID id, int version, HandlaggningsIDTyper beloppstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.beloppstyp = Objects.requireNonNull(beloppstyp,"beloppstyp can't be null");
    }
}
