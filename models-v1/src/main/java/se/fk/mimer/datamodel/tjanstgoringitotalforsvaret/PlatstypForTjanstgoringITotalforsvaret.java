package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringsPlatstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class PlatstypForTjanstgoringITotalforsvaret
{
    private UUID id;
    private int version;
    private TjanstgoringsPlatstyper platstyp;

    public PlatstypForTjanstgoringITotalforsvaret(UUID id, int version, TjanstgoringsPlatstyper platstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.platstyp = Objects.requireNonNull(platstyp, "platstyp can't be null");
    }
}
