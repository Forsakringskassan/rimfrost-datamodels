package se.fk.mimer.datamodel;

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
public class Periodisering implements DataModel
{
    private UUID id;
    private int version;
    private se.fk.mimer.datamodel.referensdata.Periodisering periodisering;

    public Periodisering(UUID id, int version, se.fk.mimer.datamodel.referensdata.Periodisering periodisering)
    {
        this.id = Objects.requireNonNull(id, "id, can't be null");
        this.version = version;
        this.periodisering = Objects.requireNonNull(periodisering, "periodisering can't be null");
    }
}
