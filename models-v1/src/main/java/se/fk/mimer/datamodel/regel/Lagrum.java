package se.fk.mimer.datamodel.regel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Setter
@Getter
@SuperBuilder
public abstract class Lagrum
{
    private String individId;

    public Lagrum(String individId)
    {
        this.individId = Objects.requireNonNull(individId, "individId can't be null");
        if(individId.isBlank())
        {
            throw new IllegalArgumentException("individId can't be blank");
        }
    }
}
