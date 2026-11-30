package se.fk.mimer.datamodel.regel;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
import lombok.NonNull;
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
public sealed abstract class Lagrum implements DataModel permits ParagrafArtikel, Punkt, Stycke
{
    @NonNull
    private UUID id;

    public Lagrum( @NonNull UUID id )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
    }
}
