package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.util.Objects;

@Getter
@Setter
@SuperBuilder( toBuilder = true )
public abstract class SakfragaIHandlaggningen extends SakfragaStallningstagande
{
    @NonNull
    private Sakfragetyper avserSakfragetyp;
    public SakfragaIHandlaggningen( @NonNull Sakfragetyper avserSakfragetyp)
    {
        this.avserSakfragetyp = Objects.requireNonNull(avserSakfragetyp,"avserSakfragetyp can't be null");
    }

    protected SakfragaIHandlaggningen() {
    }
}
