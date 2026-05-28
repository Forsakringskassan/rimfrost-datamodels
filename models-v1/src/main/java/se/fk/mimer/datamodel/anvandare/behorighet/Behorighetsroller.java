package se.fk.mimer.datamodel.anvandare.behorighet;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.behorighet.Behorighetsrolltyper;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Behorighetsroller
{
    @NotNull
    private UUID id;
    @NotNull
    @Min(1)
    private int version;
    @NotNull
    private Behorighetsrolltyper behorighetsroll;
}
