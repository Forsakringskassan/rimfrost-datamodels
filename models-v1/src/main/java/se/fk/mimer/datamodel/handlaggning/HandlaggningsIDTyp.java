package se.fk.mimer.datamodel.handlaggning;
import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;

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
public class HandlaggningsIDTyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private HandlaggningsIDTyper handlaggningsIDTyper;

    public HandlaggningsIDTyp(@NonNull UUID id, int version, @NonNull HandlaggningsIDTyper handlaggningsIDTyper)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.version = version;
        this.handlaggningsIDTyper = Objects.requireNonNull(handlaggningsIDTyper,"handlaggningsIDTyper can't be null");
    }
}
