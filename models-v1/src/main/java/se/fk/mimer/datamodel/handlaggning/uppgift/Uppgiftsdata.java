package se.fk.mimer.datamodel.handlaggning.uppgift;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Getter
@Setter
@Builder
public class Uppgiftsdata
{
    @NotNull
    private String informationsobjektsId;
    @NotNull
    private int informationsobjektsVersion;
    @NotNull
    private Informationsobjekt avserInformationsobjekt;
}
