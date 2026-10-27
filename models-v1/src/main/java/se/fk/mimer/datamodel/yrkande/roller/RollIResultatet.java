package se.fk.mimer.datamodel.yrkande.roller;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class RollIResultatet implements DataModel
{
    private UUID id;
    private IDTyp individ;
    private Yrkanderoll yrkanderoll;
    private SakfragaStallningstagande avserSakfragaStallningstagande;
    private Persontyp avserPersontyp;

    public RollIResultatet(UUID id, IDTyp individ, Yrkanderoll yrkanderoll, SakfragaStallningstagande avserSakfragaStallningstagande, Persontyp avserPersontyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.individ = Objects.requireNonNull(individ, "individ can't be null");
        this.yrkanderoll = Objects.requireNonNull(yrkanderoll, "yrkanderoll can't be null");
        this.avserSakfragaStallningstagande = Objects.requireNonNull(avserSakfragaStallningstagande, "avserSakfragaStallningstagande can't be null");
        this.avserPersontyp = Objects.requireNonNull(avserPersontyp, "avserPersontyp can't be null");
    }
}
