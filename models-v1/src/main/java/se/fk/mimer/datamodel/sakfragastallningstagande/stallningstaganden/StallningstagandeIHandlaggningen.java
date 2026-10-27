package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.util.Objects;

@Getter
@Setter
@SuperBuilder
public abstract class StallningstagandeIHandlaggningen extends SakfragaStallningstagande
{
    private Stallningstagande stallningstagande;

    public StallningstagandeIHandlaggningen(Stallningstagande stallningstagande)
    {
        this.stallningstagande = Objects.requireNonNull(stallningstagande,"stallningstagande can't be null");
    }

    protected StallningstagandeIHandlaggningen() {
    }
}
