package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class StallningstagenBosattningOchEllerArbeteISverige extends StallningstagandeIHandlaggningen
{
    private Boolean bosatt;
    private Boolean arbetar;

    public StallningstagenBosattningOchEllerArbeteISverige(Boolean bosatt, Boolean arbetar)
    {
        this.bosatt = Objects.requireNonNull(bosatt,"bosatt can't be null");
        this.arbetar = Objects.requireNonNull(arbetar,"arbetar can't be null");
    }
}
