package se.fk.mimer.datamodel.inkomst;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class InkomstAvNaringsverksamhet extends Inkomst
{
    @Builder.Default
    private String inkomstAvNaringsverksamhetValue = "NOT IMPLEMENTED YET";
}
