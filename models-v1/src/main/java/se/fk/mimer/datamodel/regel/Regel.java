package se.fk.mimer.datamodel.regel;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Collection;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Regel
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private UUID regelIdFKVERA;
    @NotNull
    private String beskrivning;
    @NotNull
    private String avslagstext;
    @NotNull
    private String referensTillFordjupadRegeltolkning;
    @NotNull
    @NotEmpty
    private Collection<Lagrum> lagrum;
}
