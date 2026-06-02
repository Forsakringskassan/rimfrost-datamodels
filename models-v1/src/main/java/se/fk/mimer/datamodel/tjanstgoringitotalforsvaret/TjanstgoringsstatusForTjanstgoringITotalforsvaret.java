package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringsStatustyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class TjanstgoringsstatusForTjanstgoringITotalforsvaret
{
    private UUID id;
    private int version;
    private TjanstgoringsStatustyper tjanstgoringsstatusTyp;

    public TjanstgoringsstatusForTjanstgoringITotalforsvaret(UUID id, int version, TjanstgoringsStatustyper tjanstgoringsstatusTyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.tjanstgoringsstatusTyp = Objects.requireNonNull(tjanstgoringsstatusTyp, "tjanstgoringsstatusTyp can't be blank");
    }
}
