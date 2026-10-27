package se.fk.mimer.datamodel.yrkande;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.Avsiktstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Avsiktstyp implements DataModel
{
    private UUID id;
    private int version;
    private Avsiktstyper avsiktstyp;

    public Avsiktstyp( UUID id,  Avsiktstyper avsiktstyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.avsiktstyp = Objects.requireNonNull(avsiktstyp, "avsiktstyp can't be null");
    }
}
