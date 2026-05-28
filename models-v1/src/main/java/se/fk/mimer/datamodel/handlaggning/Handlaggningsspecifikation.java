package se.fk.mimer.datamodel.handlaggning;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsspecifikation;

import java.util.Collection;

@Jacksonized
@Getter
@Setter
@Builder
public class Handlaggningsspecifikation
{
    @NotNull
    @NotBlank
    private String id;
    @NotNull
    @NotBlank
    private String bpmnUrl;
    @NotNull
    @NotBlank
    private String namn;
    @NotNull
    @NotBlank
    private String beskrivning;
    @NotNull
    private Collection<Uppgiftsspecifikation> anvanderUppgiftsspecifikationer;
}
