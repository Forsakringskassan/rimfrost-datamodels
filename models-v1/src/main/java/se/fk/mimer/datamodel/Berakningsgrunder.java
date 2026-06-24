package se.fk.mimer.datamodel;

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
public class Berakningsgrunder
{
    private UUID id;
    private int version;
    private se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder berakningsgrunder;

    public Berakningsgrunder(UUID id, int version, se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder berakningsgrunder)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.berakningsgrunder = Objects.requireNonNull(berakningsgrunder, "berakningsgrunder can't be null");
    }
}
