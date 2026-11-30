package se.fk.mimer.datamodel.person;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private OrganisationsFormkoder organisationsFormkod;
    @NonNull
    private JuridiskFormkodKoder juridiskFormkod;
    @NonNull
    private OrganisationsIdentitetsKoder organisationsIdentitet;
    @NonNull
    private Organisationer harFunktionIOrganisation;
    @NonNull
    private FysiskPerson arPerson;

    public Funktionar( @NonNull UUID id, int version, @NonNull OrganisationsFormkoder organisationsFormkod,
                       @NonNull JuridiskFormkodKoder juridiskFormkod,
                       @NonNull OrganisationsIdentitetsKoder organisationsIdentitet,
                       @NonNull Organisationer harFunktionIOrganisation, @NonNull FysiskPerson arPerson )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.organisationsFormkod = Objects.requireNonNull( organisationsFormkod, "organisationsFormkod can't be " +
                "null" );
        this.juridiskFormkod = Objects.requireNonNull( juridiskFormkod, "juridiskFormkod can't be null" );
        this.organisationsIdentitet = Objects.requireNonNull( organisationsIdentitet, "organisationsIdentitet can't " +
                "be null" );
        this.harFunktionIOrganisation = Objects.requireNonNull( harFunktionIOrganisation, "harFunktionIOrganisation " +
                "can't be null" );
        this.arPerson = Objects.requireNonNull( arPerson, "arPerson can't be null" );
    }
}
