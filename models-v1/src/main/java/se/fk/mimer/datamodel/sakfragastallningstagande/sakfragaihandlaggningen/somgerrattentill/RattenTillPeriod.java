package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class RattenTillPeriod extends SakfragaIHandlaggningen
{

    @NonNull
    private Double omfattningIProcent;

    public RattenTillPeriod( @NonNull Double omfattningIProcent )
    {
        this.omfattningIProcent = Objects.requireNonNull( omfattningIProcent, "omfattningIProcent can't be null" );
    }
}
