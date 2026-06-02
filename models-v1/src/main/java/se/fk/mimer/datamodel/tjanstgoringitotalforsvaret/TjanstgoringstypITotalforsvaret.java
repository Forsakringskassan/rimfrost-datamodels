package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.Tjanstgoringstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class TjanstgoringstypITotalforsvaret
{
    private UUID id;
    private int version;
    private Tjanstgoringstyper tjanstgoringstyp;

    public TjanstgoringstypITotalforsvaret(UUID id, int version, Tjanstgoringstyper tjanstgoringstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.tjanstgoringstyp = Objects.requireNonNull(tjanstgoringstyp, "tjanstgoringstyp can't be null");
    }
}
