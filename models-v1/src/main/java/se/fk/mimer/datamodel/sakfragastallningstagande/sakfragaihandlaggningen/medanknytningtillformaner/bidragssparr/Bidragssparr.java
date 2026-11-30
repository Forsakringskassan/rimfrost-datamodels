package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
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
    @NonNull
    private String kundid;
    private boolean bidragssparr;
    @NonNull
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

    public Bidragssparr( int yrkandeVersion, long utredningId, @NonNull String kundid, boolean bidragssparr,
                         @NonNull Bidragssparrstyper bidragssparrstyp, String utredningstyp, String forutsattningstyp,
                         String medvetenhetstyp, String skalighetstyp, String oskalighetsanledning,
                         String anledningstypForAndradBedomning,
                         String bidragssparrsstatus, UUID bidragssparrAndringsinformationId,
                         int bidragssparrAndringsinformationVersion,
                         BidragssparrAndringsinformation avserBidragssparrAndringsinformation )
    {
        if( yrkandeVersion < 1 )
        {
            throw new IllegalArgumentException( "yrkandeVersion can't be less than 1" );
        }
        this.yrkandeVersion = yrkandeVersion;
        this.utredningId = utredningId;
        if( utredningId < 1 )
        {
            throw new IllegalArgumentException( "utredningId can't be less than 1" );
        }
        this.kundid = Objects.requireNonNull( kundid, "kundid can't be null" );
        this.bidragssparr = bidragssparr;
        this.bidragssparrstyp = Objects.requireNonNull( bidragssparrstyp, "Bidragssparrstyp can't be null" );
        this.utredningstyp = utredningstyp;
        this.forutsattningstyp = forutsattningstyp;
        this.medvetenhetstyp = medvetenhetstyp;
        this.skalighetstyp = skalighetstyp;
        this.oskalighetsanledning = oskalighetsanledning;
        this.anledningstypForAndradBedomning = anledningstypForAndradBedomning;
        this.bidragssparrsstatus = bidragssparrsstatus;
        this.bidragssparrAndringsinformationId = bidragssparrAndringsinformationId;
        this.bidragssparrAndringsinformationVersion = bidragssparrAndringsinformationVersion;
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

    public Optional<String> getUtredningstyp()
    {
        return Optional.ofNullable( utredningstyp );
    }

    public Optional<String> getForutsattningstyp()
    {
        return Optional.ofNullable( forutsattningstyp );
    }

    public Optional<String> getMedvetenhetstyp()
    {
        return Optional.ofNullable( medvetenhetstyp );
    }

    public Optional<String> getSkalighetstyp()
    {
        return Optional.ofNullable( skalighetstyp );
    }

    public Optional<String> getOskalighetsanledning()
    {
        return Optional.ofNullable( oskalighetsanledning );
    }

    public Optional<String> getAnledningstypForAndradBedomning()
    {
        return Optional.ofNullable( anledningstypForAndradBedomning );
    }

    public Optional<String> getBidragssparrsstatus()
    {
        return Optional.ofNullable( bidragssparrsstatus );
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
