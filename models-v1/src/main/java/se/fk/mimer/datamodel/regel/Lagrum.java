package se.fk.mimer.datamodel.regel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

@Setter
@Getter
@SuperBuilder
public abstract class Lagrum
{
    @NotNull
    @NotBlank
    private String individId;
}
