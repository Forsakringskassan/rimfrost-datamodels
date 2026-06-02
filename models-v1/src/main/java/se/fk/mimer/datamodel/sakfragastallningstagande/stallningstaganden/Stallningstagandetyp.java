package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Stallningstagandetyp
{
    private UUID id;
    private int version;
    private Stallningstagandetyper stallningstagandetyp;

    public Stallningstagandetyp(UUID id, int version, Stallningstagandetyper stallningstagandetyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.stallningstagandetyp = Objects.requireNonNull(stallningstagandetyp, "stallningstagandetyp can't be null");
    }
}
