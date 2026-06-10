package se.fk.mimer.datamodel.inkomst;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.person.FysiskPerson;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION
)
@JsonSubTypes( {
        @JsonSubTypes.Type( value = InkomstAvTjanst.class, name = "InkomstAvTjanst" ),
        @JsonSubTypes.Type( value = InkomstAvNaringsverksamhet.class, name = "InkomstAvNaringsverksamhet" ),
        @JsonSubTypes.Type( value = InkomstAvKapital.class, name = "InkomstAvKapital" )
} )
public abstract class Inkomst
{
    private UUID id;
    private int version;
    private FysiskPerson avserFysiskPerson;

    public Inkomst(UUID id, FysiskPerson avserFysiskPerson)
    {
        this.id = Objects.requireNonNull(id, "in can't be null");
        this.avserFysiskPerson = Objects.requireNonNull(avserFysiskPerson, "avserFysiskPerson can't be null");
    }

    protected Inkomst() {
    }
}
