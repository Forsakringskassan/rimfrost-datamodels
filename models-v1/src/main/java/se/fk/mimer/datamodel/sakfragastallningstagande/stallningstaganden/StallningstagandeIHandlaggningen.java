package se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;

@Getter
@Setter
@SuperBuilder
public abstract class StallningstagandeIHandlaggningen extends SakfragaStallningstagande
{
    @NotNull
    private Stallningstagande stallningstagande;
}
