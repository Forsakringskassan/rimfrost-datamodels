package se.fk.mimer.datamodel.yrkande.roller;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    @NonNull
    private IDTyp individ;
    @NonNull
    private Yrkanderoll yrkanderoll;
    @NonNull
    private SakfragaStallningstagande avserSakfragaStallningstagande;
    @NonNull
    private Persontyp avserPersontyp;

    public RollIResultatet( @NonNull UUID id, @NonNull IDTyp individ, @NonNull Yrkanderoll yrkanderoll,
                            @NonNull SakfragaStallningstagande avserSakfragaStallningstagande,
                            @NonNull Persontyp avserPersontyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.individ = Objects.requireNonNull( individ, "individ can't be null" );
        this.yrkanderoll = Objects.requireNonNull( yrkanderoll, "yrkanderoll can't be null" );
        this.avserSakfragaStallningstagande = Objects.requireNonNull( avserSakfragaStallningstagande,
                "avserSakfragaStallningstagande can't be null" );
        this.avserPersontyp = Objects.requireNonNull( avserPersontyp, "avserPersontyp can't be null" );
    }
}
