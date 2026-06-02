package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Tjansteanteckning extends Basuppgift
{
    private String rubrik;
    private String anteckning;

    public Tjansteanteckning(String rubrik, String anteckning)
    {
        this.rubrik = Objects.requireNonNull(rubrik, "rubrik can't be null");
        this.anteckning = Objects.requireNonNull(anteckning, "anteckning can't be null");
    }
}
