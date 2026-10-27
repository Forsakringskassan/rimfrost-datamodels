package se.fk.mimer.datamodel.person.adress;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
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
public abstract class Adress implements DataModel
{
    private UUID id;
    private int version;

    public Adress(UUID id, int version)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
    }

    public Adress() {
    }
}
