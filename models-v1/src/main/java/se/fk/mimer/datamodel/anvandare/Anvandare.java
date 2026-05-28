package se.fk.mimer.datamodel.anvandare;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsgrupper;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroll;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;

import java.util.Collection;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Anvandare
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private IDTyp idTyp;
    @NotNull
    private Collection<ErbjudnaDatamangder> harErbjudnaDatamangder;
    @NotNull
    private Collection<ErbjudanDatamangdsgrupper> tillhorErbjudanDatamangdsgrupper;
    @NotNull
    private Collection<Behorighetsroll> harBehorighetsroll;
    @NotNull
    private Collection<Behorighetsgrupper> tillhorBehorighetsgrupper;
    @NotNull
    private Organisationsenhet avserOrganisationsenhet;
    @NotNull
    private Yrkesroll harYrkesroll;
    @NotNull
    private Collection<Team> tillhorTeam;
}
