package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.Bidragssparrgrund;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class GrundForBidragssparrutredning
{
    private UUID id;
    private int version;
    private Bidragssparrgrund bidragssparrgrund;

    public GrundForBidragssparrutredning(UUID id, Bidragssparrgrund bidragssparrgrund)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.bidragssparrgrund = Objects.requireNonNull(bidragssparrgrund, "bidragssparrgrund can't be null");
    }
}
