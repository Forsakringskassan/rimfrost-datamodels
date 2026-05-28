package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Beloppstyper;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beloppstyp
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private Beloppstyper beloppstyp;
}
