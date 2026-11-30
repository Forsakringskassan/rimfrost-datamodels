package se.fk.mimer.datamodel.person;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private IDTyp idTyp;
    @NonNull
    private Individ arEnIndivid;
    private Organisationer juridiskPersonForOrganisation;
    private FysiskPerson fysiskPerson;
    private EnskildNaringsidkare enskildNaringsidkare;

    public Persontyp( @NonNull UUID id, int version, @NonNull IDTyp idTyp, @NonNull Individ arEnIndivid,
                      Organisationer juridiskPersonForOrganisation, FysiskPerson fysiskPerson,
                      EnskildNaringsidkare enskildNaringsidkare )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.idTyp = Objects.requireNonNull( idTyp, "idTyp can't be null" );
        this.arEnIndivid = Objects.requireNonNull( arEnIndivid, "arEnIndivid can't be null" );
        if( juridiskPersonForOrganisation == null && fysiskPerson == null && enskildNaringsidkare == null )
        {
            throw new IllegalArgumentException( "En Persontyp måste vara antingen en fysisk person, en juridisk " +
                    "person eller en enskild näringsidkare." );
        }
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
