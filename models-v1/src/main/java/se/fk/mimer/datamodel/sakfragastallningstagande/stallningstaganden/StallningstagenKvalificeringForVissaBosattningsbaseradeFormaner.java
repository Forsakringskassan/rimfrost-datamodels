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
public class StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner extends StallningstagandeIHandlaggningen
{

    private boolean kvalificerad;
    private boolean overgangsbestammelsenGaller;

    public StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner( boolean kvalificerad,
                                                                            boolean overgangsbestammelsenGaller )
    {
        this.kvalificerad = kvalificerad;
        this.overgangsbestammelsenGaller = overgangsbestammelsenGaller;
    }
}
