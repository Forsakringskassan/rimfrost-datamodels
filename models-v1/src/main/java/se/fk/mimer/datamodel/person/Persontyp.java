package se.fk.mimer.datamodel.person;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Persontyp implements DataModel
{
    private UUID id;
    private int version;
    private IDTyp idTyp;
    private Individ arEnIndivid;
    private Organisationer juridiskPersonForOrganisation;
    private FysiskPerson fysiskPerson;
    private EnskildNaringsidkare enskildNaringsidkare;

    public Persontyp(UUID id, int version, IDTyp idTyp, Individ arEnIndivid, Organisationer juridiskPersonForOrganisation, FysiskPerson fysiskPerson,  EnskildNaringsidkare enskildNaringsidkare)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.idTyp = Objects.requireNonNull(idTyp, "idTyp can't be null");
        this.arEnIndivid = Objects.requireNonNull(arEnIndivid, "arEnIndivid can't be null");
        this.juridiskPersonForOrganisation = juridiskPersonForOrganisation;
        this.fysiskPerson = fysiskPerson;
        this.enskildNaringsidkare = enskildNaringsidkare;
    }

    public Optional<Organisationer> getJuridiskPersonForOrganisation()
    {
        return Optional.ofNullable( juridiskPersonForOrganisation );
    }

    public Optional<FysiskPerson> getFysiskPerson()
    {
        return Optional.ofNullable( fysiskPerson );
    }


}
