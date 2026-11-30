package se.fk.mimer.datamodel.yrkande.roller;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkanderollTyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Yrkanderoll implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private YrkanderollTyper yrkanderollTyp;

    public Yrkanderoll( @NonNull UUID id, int version, @NonNull YrkanderollTyper yrkanderollTyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.yrkanderollTyp = Objects.requireNonNull( yrkanderollTyp, "yrkanderollTyp can't be null" );
    }
}
