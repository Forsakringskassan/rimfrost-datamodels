package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.IngenSparrAnledning;

import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AnledningIngenBidragssparr
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private IngenSparrAnledning ingenSparrAnledning;
}
