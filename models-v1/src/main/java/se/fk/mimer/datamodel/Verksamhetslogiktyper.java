package se.fk.mimer.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.VerksamhetslogikBenamningar;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Verksamhetslogiktyper implements DataModel
{
    private UUID id;
    private int version;
    private VerksamhetslogikBenamningar verksamhetslogikBenamningar;

    public Verksamhetslogiktyper(UUID id,int version, VerksamhetslogikBenamningar verksamhetslogikBenamningar)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.verksamhetslogikBenamningar = Objects.requireNonNull(verksamhetslogikBenamningar, "verksamhetslogik can't be null ");
    }
}
