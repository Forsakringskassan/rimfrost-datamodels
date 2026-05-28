package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

@Getter
@Setter
@SuperBuilder
public abstract class SakfragaIHandlaggningen extends SakfragaStallningstagande
{
    @NotNull
    private Sakfragetyp avserSakfragetyp;
}
