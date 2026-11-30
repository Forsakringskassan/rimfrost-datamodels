package se.fk.mimer.datamodel.anvandare;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Team implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    private String namn;
    @NonNull
    private Teamtyp teamtyp;
    @NonNull
    private Organisationsenhet tillhorOrganisationsenhet;
    @NonNull
    private UUID kontaktAnvandare;

    public Optional<String> getNamn()
    {
        return Optional.ofNullable( namn );
    }

    public Team( @NonNull UUID id, int version, String namn, @NonNull Teamtyp teamtyp,
                 @NonNull Organisationsenhet tillhorOrganisationsenhet, @NonNull UUID kontaktAnvandare )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.namn = namn;
        this.teamtyp = Objects.requireNonNull( teamtyp, "teamtyp can't be null" );
        this.tillhorOrganisationsenhet = Objects.requireNonNull( tillhorOrganisationsenhet,
                "tillhorOrganisationsenhet can't be null" );
        this.kontaktAnvandare = Objects.requireNonNull( kontaktAnvandare, "kontaktAnvandare can't be null" );
    }
}
