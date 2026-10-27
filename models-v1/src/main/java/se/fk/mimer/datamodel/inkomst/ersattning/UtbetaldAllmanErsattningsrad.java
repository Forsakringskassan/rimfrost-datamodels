package se.fk.mimer.datamodel.inkomst.ersattning;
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
    private UUID id;
    private int version;
    private Ersattningstyp ersattningstyp;
    private ZonedDateTime from;
    private ZonedDateTime tom;
    private Double belopp;
    private UtbetaldAllmanErsattning tillhorUtbetaldAllmanErsattning;

    public UtbetaldAllmanErsattningsrad(UUID id, int version, Ersattningstyp ersattningstyp, ZonedDateTime from, ZonedDateTime tom, Double belopp, UtbetaldAllmanErsattning tillhorUtbetaldAllmanErsattning)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.version = version;
       this.ersattningstyp = Objects.requireNonNull(ersattningstyp, "ersattningstyp can't be null");
       this.from = Objects.requireNonNull(from, "from can't be null");
       this.tom = tom;
       this.belopp = Objects.requireNonNull(belopp, "belopp can't be null");
       this.tillhorUtbetaldAllmanErsattning = Objects.requireNonNull(tillhorUtbetaldAllmanErsattning, "tillhorUtbetaldAllmanErsattning can't be null");
    }

    public Optional<ZonedDateTime> getTom()
    {
        return Optional.ofNullable( tom );
    }
}
