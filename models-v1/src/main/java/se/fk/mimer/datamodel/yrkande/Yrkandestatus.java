package se.fk.mimer.datamodel.yrkande;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkandeStatus;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Yrkandestatus implements DataModel
{
    private UUID id;
    private int version;
    private YrkandeStatus status;

    public Yrkandestatus(UUID id, YrkandeStatus status)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.status = Objects.requireNonNull(status, "status can't be null");
    }
}
