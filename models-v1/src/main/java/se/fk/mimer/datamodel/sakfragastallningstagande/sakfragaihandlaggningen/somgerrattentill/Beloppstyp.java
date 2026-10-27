package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Beloppstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beloppstyp implements DataModel
{
    private UUID id;
    private int version;
    private Beloppstyper beloppstyp;

    public Beloppstyp(UUID id, int version, Beloppstyper beloppstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
        this.beloppstyp = Objects.requireNonNull(beloppstyp, "beloppstyp can't be blank");
    }
}
