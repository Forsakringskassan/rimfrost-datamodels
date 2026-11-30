package se.fk.mimer.datamodel.organisation;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Organisation implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private OrganisationsForm organisationsFormkod;
    @NonNull
    private JuridiskFormkod juridiskFormkod;
    @NonNull
    private OrganisationsIdentitet organisationsIdentitetskod;

    public Organisation( @NonNull UUID id, int version, @NonNull OrganisationsForm organisationsFormkod,
                         @NonNull JuridiskFormkod juridiskFormkod,
                         @NonNull OrganisationsIdentitet organisationsIdentitetskod )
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
        this.organisationsIdentitetskod = Objects.requireNonNull( organisationsIdentitetskod,
                "organisationsIdentitetskod can't be null" );
    }
}
