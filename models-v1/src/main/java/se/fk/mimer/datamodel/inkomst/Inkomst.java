package se.fk.mimer.datamodel.inkomst;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.person.FysiskPerson;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public abstract class Inkomst
{
    private UUID id;
    private int version;
    private FysiskPerson avserFysiskPerson;

    public Inkomst(UUID id, FysiskPerson avserFysiskPerson)
    {
        this.id = Objects.requireNonNull(id, "in can't be null");
        this.avserFysiskPerson = Objects.requireNonNull(avserFysiskPerson, "avserFysiskPerson can't be null");
    }

    protected Inkomst() {
    }
}
