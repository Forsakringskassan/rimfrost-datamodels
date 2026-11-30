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
public class UtbetaldAllmanErsattning implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private ZonedDateTime from;
    @NonNull
    private ZonedDateTime tom;
    @NonNull
    private Double ersattningsSummaForPeriod;

    public UtbetaldAllmanErsattning( @NonNull UUID id, int version, @NonNull ZonedDateTime from,
                                     @NonNull ZonedDateTime tom, @NonNull Double ersattningsSummaForPeriod )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.from = Objects.requireNonNull( from, "from can't be null" );
        this.tom = Objects.requireNonNull( tom, "tom can't be null" );
        this.ersattningsSummaForPeriod = Objects.requireNonNull( ersattningsSummaForPeriod,
                "ersattningsSummaForPeriod can't be null" );
    }
}
