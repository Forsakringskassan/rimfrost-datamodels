package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;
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
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AnledningIngenBidragssparr implements DataModel
{
    private UUID id;
    private int version;
    private IngenSparrAnledning ingenSparrAnledning;

    public AnledningIngenBidragssparr( UUID id, IngenSparrAnledning ingenSparrAnledning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.ingenSparrAnledning = Objects.requireNonNull(ingenSparrAnledning, "ingenSparrAnledning can't be null");
    }
}
