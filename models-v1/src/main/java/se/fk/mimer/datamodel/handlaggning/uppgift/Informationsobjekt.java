package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Informationsobjekt implements DataModel
{
    private String id;
    private int version;

    public Informationsobjekt(String id, int version)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
    }
}
