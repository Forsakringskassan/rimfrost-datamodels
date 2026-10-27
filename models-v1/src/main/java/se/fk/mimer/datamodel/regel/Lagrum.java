package se.fk.mimer.datamodel.regel;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.DataModel;

import java.util.Objects;
import java.util.UUID;

@Setter
@Getter
@SuperBuilder
@JsonSubTypes( {
        @JsonSubTypes.Type( value = ParagrafArtikel.class, name = "ParagrafArtikel" ),
        @JsonSubTypes.Type( value = Punkt.class, name = "Punkt" ),
        @JsonSubTypes.Type( value = Stycke.class, name = "Stycke" )
} )
public abstract class Lagrum implements DataModel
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
