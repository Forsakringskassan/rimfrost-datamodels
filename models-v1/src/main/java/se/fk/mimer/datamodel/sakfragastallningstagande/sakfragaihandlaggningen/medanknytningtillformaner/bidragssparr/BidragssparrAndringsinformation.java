package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class BidragssparrAndringsinformation implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private UUID avserBidragssparr;
    private int bidragssparrVersion;
    @NonNull
    private UUID avserYrkande;
    private int yrkandeVersion;
    @NonNull
    private String andringstyp;
    @NonNull
    private String andringsutfall;
    private String formansarendeId;

    public BidragssparrAndringsinformation( @NonNull UUID id, int version, @NonNull UUID avserBidragssparr,
                                            int bidragssparrVersion,
                                            @NonNull UUID avserYrkande, int yrkandeVersion, @NonNull String andringstyp,
                                            @NonNull String andringsutfall, String formansarendeId )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avserBidragssparr = Objects.requireNonNull( avserBidragssparr, "avserBidragssparr can't be null" );
        this.bidragssparrVersion = bidragssparrVersion;
        if( bidragssparrVersion < 1 )
        {
            throw new IllegalArgumentException( "bidragssparrVersion can't be less than 1" );
        }
        this.avserYrkande = Objects.requireNonNull( avserYrkande, "avserYrkande can't be null" );
        this.yrkandeVersion = yrkandeVersion;
        if( yrkandeVersion < 1 )
        {
            throw new IllegalArgumentException( "yrkandeVersion can't be less than 1" );
        }
        this.andringstyp = Objects.requireNonNull( andringstyp, "andringstyp can't be null" );
        this.andringsutfall = Objects.requireNonNull( andringsutfall, "andringsutfall can't be null" );
        this.formansarendeId = formansarendeId;
    }
}
