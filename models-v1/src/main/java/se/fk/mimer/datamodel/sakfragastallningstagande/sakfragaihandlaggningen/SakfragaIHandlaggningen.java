package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.util.Objects;

@Getter
@Setter
@SuperBuilder
public abstract class SakfragaIHandlaggningen extends SakfragaStallningstagande
{
    private Sakfragetyper avserSakfragetyp;
    public SakfragaIHandlaggningen(Sakfragetyper avserSakfragetyp)
    {
        this.avserSakfragetyp = Objects.requireNonNull(avserSakfragetyp,"avserSakfragetyp can't be null");
    }

    protected SakfragaIHandlaggningen() {
    }
}
