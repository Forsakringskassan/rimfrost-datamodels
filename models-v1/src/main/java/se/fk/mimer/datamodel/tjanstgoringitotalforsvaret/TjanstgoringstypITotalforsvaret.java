package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.Tjanstgoringstyper;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class TjanstgoringstypITotalforsvaret
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private Tjanstgoringstyper tjanstgoringstyp;
}
