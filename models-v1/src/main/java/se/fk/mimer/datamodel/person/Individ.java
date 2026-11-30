package se.fk.mimer.datamodel.person;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Individ implements DataModel
{
    @NonNull
    private UUID id;

    public Individ( @NonNull UUID id )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
    }
}
