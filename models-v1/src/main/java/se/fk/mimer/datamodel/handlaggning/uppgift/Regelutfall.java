package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Regelutfall implements DataModel
{
    @NonNull
    private Regelutfallstyp typ;
    private String varde;

    public Regelutfall( @NonNull Regelutfallstyp typ, String varde )
    {
        this.typ = Objects.requireNonNull( typ, "typ can't be null" );
        this.varde = varde;
    }
}
