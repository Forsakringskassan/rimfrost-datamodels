package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.SFBInkomsttyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class SFBInkomsttyp implements DataModel
{
    private UUID id;
    private int version;
    private SFBInkomsttyper SFBInkomstTyp;

    public SFBInkomsttyp(UUID id, int version, SFBInkomsttyper SFBInkomstTyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.SFBInkomstTyp = Objects.requireNonNull(SFBInkomstTyp,"SFBInkomstTyp can't be null");
    }
}
