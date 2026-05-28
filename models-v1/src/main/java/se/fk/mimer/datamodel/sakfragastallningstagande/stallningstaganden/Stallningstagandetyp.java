package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Stallningstagandetyp
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private Stallningstagandetyper stallningstagandetyp;
}
