package se.fk.mimer.datamodel.person.adress;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.DataModel;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@JsonSubTypes( {
        @JsonSubTypes.Type( value = Folkbokforingsadress.class, name = "Folkbokforingsadress" ),
} )
public sealed abstract class Adress implements DataModel permits Folkbokforingsadress
{
    @NonNull
    private UUID id;
    private int version;

    public Adress( @NonNull UUID id, int version )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
    }

    public Adress()
    {
    }
}
