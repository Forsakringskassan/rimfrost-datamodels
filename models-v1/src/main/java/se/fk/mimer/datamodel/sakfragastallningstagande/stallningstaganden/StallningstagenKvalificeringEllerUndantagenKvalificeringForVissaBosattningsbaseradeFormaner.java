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
public class StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner extends StallningstagandeIHandlaggningen
{
    private Boolean uppfylltKravPaKvalificering;
    private Boolean undantagenKravPaKvalificering;

    public StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner(Boolean uppfylltKravPaKvalificering, Boolean undantagenKravPaKvalificering)
    {
        this.uppfylltKravPaKvalificering = Objects.requireNonNull(uppfylltKravPaKvalificering, "uppfylltKravPaKvalificering can't be null");
        this.undantagenKravPaKvalificering = Objects.requireNonNull(undantagenKravPaKvalificering, "undantagenKravPaKvalificering can't be null");
    }
}
