package se.fk.mimer.datamodel.yrkande.roller;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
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
    private UUID id;
    private int version;
    private YrkanderollTyper yrkanderollTyp;

    public Yrkanderoll(UUID id, int version, YrkanderollTyper yrkanderollTyp)
    {
        this.id = Objects.requireNonNull(id, "id cam't be null");
        this.version = version;
        this.yrkanderollTyp = Objects.requireNonNull(yrkanderollTyp, "yrkanderollTyp cam't be null");
    }
}
