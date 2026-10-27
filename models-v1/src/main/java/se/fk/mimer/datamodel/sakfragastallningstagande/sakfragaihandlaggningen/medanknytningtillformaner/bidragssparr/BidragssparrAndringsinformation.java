package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;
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
    private UUID id;
    private int version;
    private UUID avserBidragssparr;
    private int bidragssparrVersion;
    private UUID avserYrkande;
    private int yrkandeVersion;
    private String andringstyp;
    private String andringsutfall;
    private String formansarendeId;

    public BidragssparrAndringsinformation(UUID id, int version, UUID avserBidragssparr, int bidragssparrVersion, UUID avserYrkande, int yrkandeVersion ,String andringstyp, String andringsutfall, String formansarendeId)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.avserBidragssparr = Objects.requireNonNull(avserBidragssparr, "avserBidragssparr can't be null");
        this.bidragssparrVersion = bidragssparrVersion;
        if(bidragssparrVersion < 1)
        {
            throw new IllegalArgumentException("bidragssparrVersion can't be less than 1");
        }
        this.avserYrkande = Objects.requireNonNull(avserYrkande, "avserYrkande can't be null");
        this.yrkandeVersion = yrkandeVersion;
        if(yrkandeVersion < 1)
        {
            throw new IllegalArgumentException("yrkandeVersion can't be less than 1");
        }
        this.andringstyp = Objects.requireNonNull(andringstyp, "andringstyp can't be null");
        this.andringsutfall = Objects.requireNonNull(andringsutfall, "andringsutfall can't be null");
        this.formansarendeId = formansarendeId;
    }
}
