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
public class TjanstgoringITotalforsvaretTyp
{
    private UUID id;
    private int version;
    private Tjanstgoringstyper tjanstgoringstyp;

    public TjanstgoringITotalforsvaretTyp(UUID id, int version, Tjanstgoringstyper tjanstgoringstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.tjanstgoringstyp = Objects.requireNonNull(tjanstgoringstyp, "tjanstgoringstyp can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
    }
}
