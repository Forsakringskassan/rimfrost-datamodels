package se.fk.mimer.datamodel.regel;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Stycke extends Lagrum
{
    public Stycke( UUID id, String individId, String styckeBeskrivning, String referensTillAnnanForfattning )
    {
        super( id, individId );
        this.styckeBeskrivning = Objects.requireNonNull(styckeBeskrivning,"styckeBeskrivning can't be null");
        if(styckeBeskrivning.isBlank())
        {
            throw new IllegalArgumentException("styckeBeskrivning can't be null");
        }
        this.referensTillAnnanForfattning = Objects.requireNonNull(referensTillAnnanForfattning, "referensTillAnnanForfattning can't be null");
        if(referensTillAnnanForfattning.isBlank())
        {
            throw new IllegalArgumentException("referensTillAnnanForfattning can't be null");
        }
    }
    private String styckeBeskrivning;
    private String referensTillAnnanForfattning;
}
