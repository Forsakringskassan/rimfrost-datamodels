package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Setter
@Getter
@SuperBuilder
public class Bidragssparr extends SakfragaIHandlaggningen
{
    @NotNull
    private UUID formanssparr;
    @NotNull
    @Min(1)
    private int yrkandeVersion;
    @NotNull
    @Min(1)
    private long utredningId;
    @NotNull
    private String kundid;
    @NotNull
    private boolean bidragssparr;
    @NotNull
    private Bidragssparrsgrupp bspGrupp;
    @NotNull
    private String feltyp;
    @NotNull
    private String forutsattningstyp;
    @NotNull
    private String medvetenhetstyp;
    @NotNull
    private String skalighetstyp;
    @NotNull
    private String oskalighetsanledning;
    @NotNull
    private String anledningstypForAndradBedomning;
    @NotNull
    private String bidragssparrsstatus;
    private UUID bidragssparrAndringsinformationId;
    @NotNull
    @Min(0)
    private int bidragssparrAndringsinformationVersion;
    @Setter( AccessLevel.NONE )
    private BidragssparrAndringsinformation avserBidragssparrAndringsinformation;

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
