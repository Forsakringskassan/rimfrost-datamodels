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
    private boolean bosatt;
    private boolean arbetar;

    public StallningstagenBosattningOchEllerArbeteISverige( boolean bosatt, boolean arbetar )
    {
        this.bosatt = bosatt;
        this.arbetar = arbetar;
    }
}
