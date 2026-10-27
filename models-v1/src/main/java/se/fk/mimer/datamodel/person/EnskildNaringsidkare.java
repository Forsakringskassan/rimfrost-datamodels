package se.fk.mimer.datamodel.person;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class EnskildNaringsidkare implements DataModel
{
    private UUID id;
    @Builder.Default
    private String value = "NOT IMPLEMENTED YET";
}
