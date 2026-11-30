package se.fk.mimer.datamodel.inkomst;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.DataModel;
import se.fk.mimer.datamodel.person.FysiskPerson;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@JsonSubTypes( {
        @JsonSubTypes.Type( value = InkomstAvTjanst.class, name = "InkomstAvTjanst" ),
        @JsonSubTypes.Type( value = InkomstAvNaringsverksamhet.class, name = "InkomstAvNaringsverksamhet" ),
        @JsonSubTypes.Type( value = InkomstAvKapital.class, name = "InkomstAvKapital" )
} )
public sealed abstract class Inkomst implements DataModel permits InkomstAvTjanst, InkomstAvNaringsverksamhet,
        InkomstAvKapital
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private FysiskPerson avserFysiskPerson;

    public Inkomst( @NonNull UUID id, int version, @NonNull FysiskPerson avserFysiskPerson )
    {
        this.id = Objects.requireNonNull( id, "in can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avserFysiskPerson = Objects.requireNonNull( avserFysiskPerson, "avserFysiskPerson can't be null" );
    }

    protected Inkomst()
    {
    }
}
