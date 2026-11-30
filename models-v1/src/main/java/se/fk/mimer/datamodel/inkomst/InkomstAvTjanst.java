package se.fk.mimer.datamodel.inkomst;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.inkomst.ersattning.SpecificeradErsattningsperiod;

import java.util.Collection;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public non-sealed class InkomstAvTjanst extends Inkomst
{
    @NonNull
    private Anstallning avserAnstallningar;
    @NonNull
    private Collection<SpecificeradErsattningsperiod> avserSpecificeradeErsattningsperioder;

    public InkomstAvTjanst( @NonNull Anstallning avserAnstallningar,
                            @NonNull Collection<SpecificeradErsattningsperiod> avserSpecificeradeErsattningsperioder )
    {
        this.avserAnstallningar = Objects.requireNonNull( avserAnstallningar, "avserAnstallningar can't be null" );
        this.avserSpecificeradeErsattningsperioder = Objects.requireNonNull( avserSpecificeradeErsattningsperioder,
                "avserSpecificeradeErsattningsperioder can't be null" );
    }
}
