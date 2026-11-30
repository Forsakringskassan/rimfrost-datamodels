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
public class UtbetaldAllmanErsattningsrad implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Ersattningstyp ersattningstyp;
    @NonNull
    private ZonedDateTime from;
    @NonNull
    private ZonedDateTime tom;
    @NonNull
    private Double belopp;
    @NonNull
    private UtbetaldAllmanErsattning tillhorUtbetaldAllmanErsattning;

    public UtbetaldAllmanErsattningsrad( @NonNull UUID id, int version,
                                         @NonNull Ersattningstyp ersattningstyp, @NonNull ZonedDateTime from,
                                         @NonNull ZonedDateTime tom, @NonNull Double belopp,
                                         @NonNull UtbetaldAllmanErsattning tillhorUtbetaldAllmanErsattning )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.ersattningstyp = Objects.requireNonNull( ersattningstyp, "ersattningstyp can't be null" );
        this.from = Objects.requireNonNull( from, "from can't be null" );
        this.tom = Objects.requireNonNull( tom, "tom can't be null" );
        this.belopp = Objects.requireNonNull( belopp, "belopp can't be null" );
        this.tillhorUtbetaldAllmanErsattning = Objects.requireNonNull( tillhorUtbetaldAllmanErsattning,
                "tillhorUtbetaldAllmanErsattning can't be null" );
    }
}
