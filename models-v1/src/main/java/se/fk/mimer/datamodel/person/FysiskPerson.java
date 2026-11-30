package se.fk.mimer.datamodel.person;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.person.adress.Adress;

import java.util.Objects;
import java.util.Optional;

@Jacksonized
@Getter
@Setter
@Builder
public class FysiskPerson implements DataModel
{
    @NonNull
    private String id;
    @NonNull
    private String efternamn;
    @NonNull
    private String fornamn;
    @NonNull
    private String kon;
    private Adress adress;

    public FysiskPerson( @NonNull String id, @NonNull String efternamn, @NonNull String fornamn, @NonNull String kon,
                         Adress adress )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( id.isBlank() )
        {
            throw new IllegalArgumentException( "id can't be blank" );
        }
        this.efternamn = Objects.requireNonNull( efternamn, "efternamn can't be null" );
        if( efternamn.isBlank() )
        {
            throw new IllegalArgumentException( "efternamn can't be blank" );
        }
        this.fornamn = Objects.requireNonNull( fornamn, "fornamn can't be null" );
        if( fornamn.isBlank() )
        {
            throw new IllegalArgumentException( "efternamn can't be blank" );
        }
        this.kon = Objects.requireNonNull( kon, "kon can't be null" );
        if( kon.isBlank() )
        {
            throw new IllegalArgumentException( "kon can't be blank" );
        }
        this.adress = adress;
    }

    public Optional<Adress> getAdress()
    {
        return Optional.ofNullable( adress );
    }
}
