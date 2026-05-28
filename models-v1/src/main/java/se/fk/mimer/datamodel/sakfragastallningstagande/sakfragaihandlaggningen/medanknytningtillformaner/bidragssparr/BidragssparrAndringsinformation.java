package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class BidragssparrAndringsinformation
{
    @NotNull
    private UUID id;
    @NotNull
    @Min(1)
    private int version;
    @NotNull
    private UUID avserBidragssparr;
    @NotNull
    @Min(1)
    private int bidragssparrVersion;
    @NotNull
    private UUID avserYrkande;
    @NotNull
    @Min(1)
    private int yrkandeVersion;
    @NotNull
    private String andringstyp;
    @NotNull
    private String andringsutfall;
    @NotNull
    private String formansarendeId;
}
