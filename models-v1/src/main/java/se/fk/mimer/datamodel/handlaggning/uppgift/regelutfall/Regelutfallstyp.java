package se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.handlaggning.Regelutfallstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Regelutfallstyp
{
    private UUID id;
    private int version;
    private Regelutfallstyper regelutfall;

    public Regelutfallstyp(UUID id, int version ,Regelutfallstyper regelutfall)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.regelutfall = Objects.requireNonNull(regelutfall, "regelutfall can't be null");
    }
}
