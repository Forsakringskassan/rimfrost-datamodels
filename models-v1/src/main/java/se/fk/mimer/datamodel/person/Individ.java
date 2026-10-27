package se.fk.mimer.datamodel.person;
import se.fk.mimer.datamodel.DataModel;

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
public class Individ implements DataModel
{
    private UUID id;

    public Individ(UUID id)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
    }
}
