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
    private Boolean kvalificerad;
    private Boolean overgangsbestammelsenGaller;

    public StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner(Boolean kvalificerad, Boolean overgangsbestammelsenGaller)
    {
        this.kvalificerad = Objects.requireNonNull(kvalificerad, "kvalificerad can't be null");
        this.overgangsbestammelsenGaller = Objects.requireNonNull(overgangsbestammelsenGaller, "overgangsbestammelsenGaller can't be null");
    }
}
