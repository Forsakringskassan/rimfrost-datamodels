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
public class Punkt extends Lagrum
{
    public Punkt( UUID id, String individId, String punktSekvens, String punktBeskrivning, String referensTillAnnanForfattning )
    {
        super( id, individId );
        this.punktSekvens = Objects.requireNonNull(punktSekvens, "punktSekvens can't be null");
        if(punktSekvens.isBlank())
        {
            throw new IllegalArgumentException("punktSekvens can't be blank");
        }
        this.punktBeskrivning = Objects.requireNonNull(punktBeskrivning, "punktBeskrivning can't be null");
        if(punktBeskrivning.isBlank())
        {
            throw new IllegalArgumentException("punktBeskrivning can't be blank");
        }
        this.referensTillAnnanForfattning = Objects.requireNonNull(referensTillAnnanForfattning, "referensTillAnnanForfattning can't be null");
        if(referensTillAnnanForfattning.isBlank())
        {
            throw new IllegalArgumentException("referensTillAnnanForfattning can't be blank");
        }
    }
    private String punktSekvens;
    private String punktBeskrivning;
    private String referensTillAnnanForfattning;
}
