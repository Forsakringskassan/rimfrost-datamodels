package se.fk.mimer.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.IDTyper;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;

import java.util.Optional;
import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class IDTyp implements DataModel
{
    private UUID id;
    private int version;
    private IDTyper idTyp;
    private String varde;
    private Organisationer avserOrganisation;

    public Optional<Organisationer> getAvserOrganisation()
    {
        return Optional.ofNullable( avserOrganisation );
    }
    public IDTyp(UUID id, int version, IDTyper idTyp,String varde, Organisationer avserOrganisation)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.idTyp = Objects.requireNonNull(idTyp, "idTyp can't be null");
        this.varde = Objects.requireNonNull(varde, "varde can't be null");
        if (varde.isBlank()) {
            throw new IllegalArgumentException("varde can't be blank");
        }
        this.avserOrganisation = avserOrganisation;
    }


}
