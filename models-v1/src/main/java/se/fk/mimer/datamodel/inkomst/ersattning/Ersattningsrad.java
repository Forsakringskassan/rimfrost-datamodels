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
public class Ersattningsrad implements DataModel
{
    private UUID id;
    private int version;
    private ErsattningsradTyp ersattningsradTyp;
    private ZonedDateTime from;
    private ZonedDateTime tom;
    private Double belopp;
    private SpecificeradErsattningsperiod tillhorSpecificeradErsattningsperiod;

    public Ersattningsrad(UUID id, int version, ErsattningsradTyp ersattningsradTyp, ZonedDateTime from, ZonedDateTime tom, Double belopp, SpecificeradErsattningsperiod tillhorSpecificeradErsattningsperiod)
    {
        this.id = Objects.requireNonNull(id, "id can'tbe null");
        this.version = version;
        this.ersattningsradTyp = Objects.requireNonNull(ersattningsradTyp, "ersattningsradTyp can'tbe null");
        this.from = Objects.requireNonNull(from, "from can'tbe null");
        this.tom = tom;
        this.belopp = Objects.requireNonNull(belopp, "belopp can'tbe null");
        this.tillhorSpecificeradErsattningsperiod = Objects.requireNonNull(tillhorSpecificeradErsattningsperiod, "tillhorSpecificeradErsattningsperiod can'tbe null");
    }

    public Optional<ZonedDateTime> getTom()
    {
        return Optional.ofNullable( tom );
    }
}
