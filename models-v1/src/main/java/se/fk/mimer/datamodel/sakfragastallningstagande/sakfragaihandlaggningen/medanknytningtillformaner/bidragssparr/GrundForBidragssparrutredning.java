package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;
import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.Bidragssparrgrund;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class GrundForBidragssparrutredning implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Bidragssparrgrund bidragssparrgrund;

    public GrundForBidragssparrutredning(@NonNull UUID id, int version, @NonNull Bidragssparrgrund bidragssparrgrund)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.bidragssparrgrund = Objects.requireNonNull(bidragssparrgrund, "bidragssparrgrund can't be null");
    }
}
