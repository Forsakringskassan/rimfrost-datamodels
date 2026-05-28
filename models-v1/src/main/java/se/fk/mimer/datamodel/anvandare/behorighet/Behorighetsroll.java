package se.fk.mimer.datamodel.anvandare.behorighet;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsroll
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    @NotBlank
    private String namn;
    @NotNull
    private String beskrivning;
    @NotNull
    private Behorighetsroller behorighetsroll;
    private Behorighetsgrupper tillhorBehorighetsgrupp;

    public Optional<Behorighetsgrupper> getTillhorBehorighetsgrupp()
    {
        return Optional.ofNullable( tillhorBehorighetsgrupp );
    }
}
