package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.BedomdInkomst;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class StallningstagnaInkomsttyper
{
    private UUID id;
    private int version;
    private BedomdInkomst bedomdInkomst;

    public StallningstagnaInkomsttyper(UUID id, int version, BedomdInkomst bedomdInkomst)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.bedomdInkomst = Objects.requireNonNull(bedomdInkomst, "bedomdInkomst can't be null");
    }
}
