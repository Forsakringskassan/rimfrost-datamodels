package se.fk.mimer.datamodel;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private IDTyper idTyp;
    @NonNull
    private String varde;
    @NonNull
    private Organisationer avserOrganisation;

    public IDTyp( @NonNull UUID id, int version, @NonNull IDTyper idTyp, @NonNull String varde,
                  @NonNull Organisationer avserOrganisation )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.idTyp = Objects.requireNonNull( idTyp, "idTyp can't be null" );
        this.varde = Objects.requireNonNull( varde, "varde can't be null" );
        if( varde.isBlank() )
        {
            throw new IllegalArgumentException( "varde can't be blank" );
        }
        this.avserOrganisation = Objects.requireNonNull( avserOrganisation );
    }


}
