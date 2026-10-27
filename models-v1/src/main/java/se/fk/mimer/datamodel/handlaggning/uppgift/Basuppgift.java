package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;

import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.Objects;

@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public abstract class Basuppgift implements DataModel
{
    private UUID id;
    private int version;
    private ZonedDateTime skapadTS;
    private IDTyp utforare;
    private Handlaggning utforsIHandlaggning;

    public Basuppgift(UUID id, ZonedDateTime skapadTS, IDTyp utforare, Handlaggning utforsIHandlaggning)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.skapadTS = Objects.requireNonNull(skapadTS, "skapadTS can't be null");
        this.utforare = Objects.requireNonNull(utforare, "utforare can't be null");
        this.utforsIHandlaggning = Objects.requireNonNull(utforsIHandlaggning, "utforsIHandlaggning can't be null");

    }

    protected Basuppgift() {
    }
}
