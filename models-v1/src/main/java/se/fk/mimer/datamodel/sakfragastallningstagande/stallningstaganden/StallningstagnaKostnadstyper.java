package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.BedomdKostnad;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class StallningstagnaKostnadstyper
{
    private UUID id;
    private int version;
    private BedomdKostnad bedomdKostnad;

    public StallningstagnaKostnadstyper(UUID id, int version, BedomdKostnad bedomdKostnad)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.bedomdKostnad = Objects.requireNonNull(bedomdKostnad, "bedomdKostnad can't be null");
    }
}
