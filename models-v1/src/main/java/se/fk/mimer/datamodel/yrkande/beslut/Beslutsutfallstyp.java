package se.fk.mimer.datamodel.yrkande.beslut;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Beslutsutfall;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Beslutsutfallstyp implements DataModel
{
    private UUID id;
    private int version;
    private Beslutsutfall beslutsutfall;

    public Beslutsutfallstyp(UUID id, Beslutsutfall beslutsutfall)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.beslutsutfall = Objects.requireNonNull(beslutsutfall, "beslutsutfall can't be null");
    }
}
