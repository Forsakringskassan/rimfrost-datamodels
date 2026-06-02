package se.fk.mimer.datamodel.person;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.JuridiskFormkod;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.organisation.OrganisationsForm;
import se.fk.mimer.datamodel.organisation.OrganisationsIdentitet;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Funktionar
{
    private UUID id;
    private int version;
    private OrganisationsForm organisationsFormkod;
    private JuridiskFormkod juridiskFormkod;
    private OrganisationsIdentitet organisationsIdentitet;
    private Organisation harFunktionIOrganisation;
    private FysiskPerson arPerson;

    public Funktionar(UUID id, int version, OrganisationsForm organisationsFormkod, JuridiskFormkod juridiskFormkod,OrganisationsIdentitet organisationsIdentitet,  Organisation harFunktionIOrganisation, FysiskPerson arPerson)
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
