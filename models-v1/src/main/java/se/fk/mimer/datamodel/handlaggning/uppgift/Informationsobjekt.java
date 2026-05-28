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
public class Informationsobjekt
{
    @NotNull
    private String id;
    @NotNull
    private int version;
}
