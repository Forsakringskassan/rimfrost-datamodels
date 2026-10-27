package se.fk.mimer.datamodel.person;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.organisation.JuridiskFormkodKoder;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsFormkoder;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Funktionar implements DataModel
{
    private UUID id;
    private int version;
    private OrganisationsFormkoder organisationsFormkod;
    private JuridiskFormkodKoder juridiskFormkod;
    private OrganisationsIdentitetsKoder organisationsIdentitet;
    private Organisationer harFunktionIOrganisation;
    private FysiskPerson arPerson;

    public Funktionar(UUID id, int version, OrganisationsFormkoder organisationsFormkod, JuridiskFormkodKoder juridiskFormkod,OrganisationsIdentitetsKoder organisationsIdentitet,  Organisationer harFunktionIOrganisation, FysiskPerson arPerson)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.organisationsFormkod = Objects.requireNonNull(organisationsFormkod, "organisationsFormkod can't be null");
        this.juridiskFormkod = Objects.requireNonNull(juridiskFormkod, "juridiskFormkod can't be null");
        this.organisationsIdentitet = Objects.requireNonNull(organisationsIdentitet, "organisationsIdentitet can't be null");
        this.harFunktionIOrganisation = Objects.requireNonNull(harFunktionIOrganisation, "harFunktionIOrganisation can't be null");
        this.arPerson = Objects.requireNonNull(arPerson, "arPerson can't be null");
    }
}
