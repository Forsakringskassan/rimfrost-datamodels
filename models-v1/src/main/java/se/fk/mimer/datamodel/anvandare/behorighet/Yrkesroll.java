package se.fk.mimer.datamodel.anvandare.behorighet;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.Yrkesroller;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Yrkesroll implements DataModel
{
    private UUID id;
    private int version;
    private Yrkesroller yrkesroll;
    public Yrkesroll(UUID id, int version, Yrkesroller yrkesroll)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.yrkesroll = Objects.requireNonNull(yrkesroll, "yrkesroll can't be null");
    }
}
