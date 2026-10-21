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
public class StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner extends StallningstagandeIHandlaggningen
{
    private boolean synnerligaSkalFinns;

    public StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner(Boolean synnerligaSkalFinns)
    {
        this.synnerligaSkalFinns = Objects.requireNonNull(synnerligaSkalFinns, "synnerligaSkalFinns can't be null");
    }
}



