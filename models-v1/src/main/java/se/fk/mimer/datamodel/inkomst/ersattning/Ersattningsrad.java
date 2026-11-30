package se.fk.mimer.datamodel.inkomst.ersattning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Ersattningsrad implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private ErsattningsradTyp ersattningsradTyp;
    @NonNull
    private ZonedDateTime from;
    @NonNull
    private ZonedDateTime tom;
    @NonNull
    private Double belopp;
    @NonNull
    private SpecificeradErsattningsperiod tillhorSpecificeradErsattningsperiod;

    public Ersattningsrad( @NonNull UUID id, int version, @NonNull ErsattningsradTyp ersattningsradTyp,
                           @NonNull ZonedDateTime from, @NonNull ZonedDateTime tom, @NonNull Double belopp,
                           @NonNull SpecificeradErsattningsperiod tillhorSpecificeradErsattningsperiod )
    {
        this.id = Objects.requireNonNull( id, "id can'tbe null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.ersattningsradTyp = Objects.requireNonNull( ersattningsradTyp, "ersattningsradTyp can'tbe null" );
        this.from = Objects.requireNonNull( from, "from can'tbe null" );
        this.tom = Objects.requireNonNull( tom, "tom can't be null" );
        this.belopp = Objects.requireNonNull( belopp, "belopp can'tbe null" );
        this.tillhorSpecificeradErsattningsperiod = Objects.requireNonNull( tillhorSpecificeradErsattningsperiod,
                "tillhorSpecificeradErsattningsperiod can'tbe null" );
    }
}
