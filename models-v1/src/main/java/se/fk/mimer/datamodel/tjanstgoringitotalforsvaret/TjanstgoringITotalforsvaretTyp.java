package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import jakarta.validation.constraints.Min;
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
public class TjanstgoringITotalforsvaretTyp
{
    @NotNull
    private UUID id;
    @NotNull
    @Min(1)
    private int version;
    @NotNull
    private Tjanstgoringstyper tjanstgoringstyp;
}
