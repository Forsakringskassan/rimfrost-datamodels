package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bidragssparrstyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Setter
@Getter
@SuperBuilder
public class Bidragssparr extends SakfragaIHandlaggningen
{
    private int yrkandeVersion;
    private long utredningId;
    private String kundid;
    private boolean bidragssparr;
    private Bidragssparrstyper bidragssparrstyp;
    private String utredningstyp;
    private String forutsattningstyp;
    private String medvetenhetstyp;
    private String skalighetstyp;
    private String oskalighetsanledning;
    private String anledningstypForAndradBedomning;
    private String bidragssparrsstatus;
    private UUID bidragssparrAndringsinformationId;
    private int bidragssparrAndringsinformationVersion;
    @Setter( AccessLevel.NONE )
    private BidragssparrAndringsinformation avserBidragssparrAndringsinformation;

    public Bidragssparr( int yrkandeVersion, long utredningId, String kundid, boolean bidragssparr
            , Bidragssparrstyper bidragssparrstyp, String utredningstyp, String forutsattningstyp, String medvetenhetstyp,
                         String skalighetstyp, String oskalighetsanledning, String anledningstypForAndradBedomning,
                         String bidragssparrsstatus, UUID bidragssparrAndringsinformationId,
                         int bidragssparrAndringsinformationVersion,
                         BidragssparrAndringsinformation avserBidragssparrAndringsinformation )
    {
        this.yrkandeVersion = yrkandeVersion;
        if( yrkandeVersion < 1 )
        {
            throw new IllegalArgumentException( "yrkandeVersion can't be less than 1" );
        }
        this.utredningId = utredningId;
        if( utredningId < 1 )
        {
            throw new IllegalArgumentException( "utredningId can't be less than 1" );
        }
        this.kundid = Objects.requireNonNull( kundid, "kundid can't be null" );
        this.bidragssparr = Objects.requireNonNull( bidragssparr, "bidragssparr can't be null" );
        this.bidragssparrstyp = Objects.requireNonNull( bidragssparrstyp, "Bidragssparrstyp can't be null" );
        this.utredningstyp = Objects.requireNonNull( utredningstyp, "feltyp can't be null" );
        this.forutsattningstyp = Objects.requireNonNull( forutsattningstyp, "forutsattningstyp can't be null" );
        this.medvetenhetstyp = Objects.requireNonNull( medvetenhetstyp, "medvetenhetstyp can't be null" );
        this.skalighetstyp = Objects.requireNonNull( skalighetstyp, "skalighetstyp can't be null" );
        this.oskalighetsanledning = Objects.requireNonNull( oskalighetsanledning, "oskalighetsanledning can't be " +
                "null" );
        this.anledningstypForAndradBedomning = Objects.requireNonNull( anledningstypForAndradBedomning,
                "anledningstypForAndradBedomning can't be null" );
        this.bidragssparrsstatus = Objects.requireNonNull( bidragssparrsstatus, "bidragssparrsstatus can't be null" );
        this.bidragssparrAndringsinformationId = bidragssparrAndringsinformationId;
        this.bidragssparrsstatus = Objects.requireNonNull( bidragssparrsstatus, "bidragssparrsstatus can't be null" );
        this.bidragssparrAndringsinformationId = bidragssparrAndringsinformationId;
        this.bidragssparrAndringsinformationVersion = Objects.requireNonNull( bidragssparrAndringsinformationVersion,
                "bidragssparrAndringsinformationVersion can't be null" );
        if( bidragssparrAndringsinformationVersion < 0 )
        {
            throw new IllegalArgumentException( "bidragssparrAndringsinformationVersion can't be less than 0" );
        }
        this.avserBidragssparrAndringsinformation = avserBidragssparrAndringsinformation;
    }

    public void setBidragssparrAndringsinformation(
            UUID id, int version, String andringstyp, String andringsutfall, String formansarendeId
    )
    {
        this.avserBidragssparrAndringsinformation = BidragssparrAndringsinformation.builder()
                .id( id )
                .version( version )
                .avserBidragssparr( super.getId() )
                .bidragssparrVersion( super.getVersion() )
                .yrkandeVersion( yrkandeVersion )
                .avserYrkande( super.getFaststallsForYrkande() )
                .andringstyp( andringstyp )
                .andringsutfall( andringsutfall )
                .formansarendeId( formansarendeId )
                .build();
        this.bidragssparrAndringsinformationId = id;
        this.bidragssparrAndringsinformationVersion = version;
    }

    public void removeBidragssparrAndringsinformation()
    {
        this.avserBidragssparrAndringsinformation = null;
        this.bidragssparrAndringsinformationId = null;
        this.bidragssparrAndringsinformationVersion = 0;
    }

    public Optional<UUID> getBidragssparrAndringsinformationId()
    {
        return Optional.ofNullable( bidragssparrAndringsinformationId );
    }

    public Optional<BidragssparrAndringsinformation> getAvserBidragssparrAndringsinformation()
    {
        return Optional.ofNullable( avserBidragssparrAndringsinformation );
    }
}
