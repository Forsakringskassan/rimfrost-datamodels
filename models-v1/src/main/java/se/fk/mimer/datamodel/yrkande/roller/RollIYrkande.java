package se.fk.mimer.datamodel.yrkande.roller;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.person.Persontyp;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class RollIYrkande implements DataModel
{
    private UUID id;
    private IDTyp individ;
    private Yrkanderoll yrkanderoll;
    private UUID avserYrkande;
    private Persontyp avserPersontyp;

    public RollIYrkande(UUID id, IDTyp individ, Yrkanderoll yrkanderoll, UUID avserYrkande, Persontyp avserPersontyp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.individ = Objects.requireNonNull(individ, "individ can't be null");
        this.yrkanderoll = Objects.requireNonNull(yrkanderoll, "yrkanderoll can't be null");
        this.avserYrkande = Objects.requireNonNull(avserYrkande, "avserYrkande can't be null");
        this.avserPersontyp = Objects.requireNonNull(avserPersontyp, "avserPersontyp can't be null");
    }
}
