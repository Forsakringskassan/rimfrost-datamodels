package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.IngenSparrAnledning;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class AnledningIngenBidragssparr implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private IngenSparrAnledning ingenSparrAnledning;

    public AnledningIngenBidragssparr( @NonNull UUID id, int version, @NonNull IngenSparrAnledning ingenSparrAnledning )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.ingenSparrAnledning = Objects.requireNonNull( ingenSparrAnledning, "ingenSparrAnledning can't be null" );
    }
}
