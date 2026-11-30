package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public non-sealed class Tjansteanteckning extends Basuppgift
{
    @NonNull
    private String rubrik;
    @NonNull
    private String anteckning;

    public Tjansteanteckning( @NonNull String rubrik, @NonNull String anteckning )
    {
        this.rubrik = Objects.requireNonNull( rubrik, "rubrik can't be null" );
        this.anteckning = Objects.requireNonNull( anteckning, "anteckning can't be null" );
    }
}
