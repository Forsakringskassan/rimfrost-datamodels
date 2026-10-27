package se.fk.mimer.datamodel.yrkande.beslut;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Avslutstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Avslutstyp implements DataModel
{
    private UUID id;
    private int version;
    private Avslutstyper avslutstyp;

    public Avslutstyp(UUID id, Avslutstyper avslutstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.avslutstyp = Objects.requireNonNull(avslutstyp,"avslutstyp can't be null");
    }
}
