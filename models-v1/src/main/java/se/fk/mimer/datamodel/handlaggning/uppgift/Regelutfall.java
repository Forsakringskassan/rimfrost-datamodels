package se.fk.mimer.datamodel.handlaggning.uppgift;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;

@Jacksonized
@Getter
@Setter
@Builder
public class Regelutfall
{
    @NotNull
    private Regelutfallstyp typ;
    private String varde;
}
