package se.fk.mimer.datamodel.regel;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Setter
@Getter
@SuperBuilder
@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION
)
@JsonSubTypes( {
        @JsonSubTypes.Type( value = ParagrafArtikel.class, name = "ParagrafArtikel" ),
        @JsonSubTypes.Type( value = Stycke.class, name = "Stycke" ),
        @JsonSubTypes.Type( value = Punkt.class, name = "Punkt" )
} )
public abstract class Lagrum
{
    private UUID id;
    private String individId;

    public Lagrum(UUID id, String individId)
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.individId = Objects.requireNonNull(individId, "individId can't be null");
        if(individId.isBlank())
        {
            throw new IllegalArgumentException("individId can't be blank");
        }
    }
}
