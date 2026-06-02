package se.fk.mimer.datamodel.person.adress;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION
)
@JsonSubTypes( {
        @JsonSubTypes.Type( value = Folkbokforingsadress.class, name = "folkbokforingsadress" ),
} )
public abstract class Adress
{
    private UUID id;
    private int version;

    public Adress(UUID id, int version)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
    }

    protected Adress() {
    }
}
