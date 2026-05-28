package se.fk.mimer.datamodel;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.VerksamhetslogikBenamningar;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Verksamhetslogiktyper
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private VerksamhetslogikBenamningar verksamhetslogikBenamningar;
}
