package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringsPlikttyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class PlikttypForTjanstgoringITotalforsvaret
{
    private UUID id;
    private int version;
    private TjanstgoringsPlikttyper tjanstgoringsPlikttyp;

    public PlikttypForTjanstgoringITotalforsvaret(UUID id, int version, TjanstgoringsPlikttyper tjanstgoringsPlikttyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
        this.tjanstgoringsPlikttyp = Objects.requireNonNull(tjanstgoringsPlikttyp, "tjanstgoringsPlikttyp can't be null");
    }
}
