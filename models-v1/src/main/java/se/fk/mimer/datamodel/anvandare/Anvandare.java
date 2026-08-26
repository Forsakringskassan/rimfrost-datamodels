package se.fk.mimer.datamodel.anvandare;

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
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Anvandare
{
    private UUID id;
    private int version;
    private IDTyp idTyp;
    private Collection<ErbjudnaDatamangderClass> harErbjudnaDatamangderClass;
    private Collection<ErbjudnaDatamangdsgrupperClass> tillhorErbjudnaDatamangdsgrupperClass;
    private Collection<Behorighetsroll> harBehorighetsroll;
    private Collection<Behorighetsgrupper> tillhorBehorighetsgrupper;
    private Organisationsenhet avserOrganisationsenhet;
    private Yrkesroll harYrkesroll;
    private Collection<Team> tillhorTeam;

    public Anvandare(UUID id, int version, IDTyp idTyp, Collection<ErbjudnaDatamangderClass> harErbjudnaDatamangderClass,
                     Collection<ErbjudnaDatamangdsgrupperClass> tillhorErbjudnaDatamangdsgrupperClass, Collection<Behorighetsroll> harBehorighetsroll, Collection<Behorighetsgrupper> tillhorBehorighetsgrupper, Organisationsenhet avserOrganisationsenhet, Yrkesroll harYrkesroll, Collection<Team> tillhorTeam)
    {
      this.id = Objects.requireNonNull(id, "id can't be null");
      this.version = version;
      this.idTyp = Objects.requireNonNull(idTyp, "idTyp can't be null");
      this.harErbjudnaDatamangderClass = Objects.requireNonNull(harErbjudnaDatamangderClass, "harErbjudnaDatamangder can't be null");
      this.tillhorErbjudnaDatamangdsgrupperClass = Objects.requireNonNull(tillhorErbjudnaDatamangdsgrupperClass, "tillhorErbjudanDatamangdsgrupper can't be null");
      this.harBehorighetsroll = Objects.requireNonNull(harBehorighetsroll, "harBehorighetsroll can't be null");
      this.tillhorBehorighetsgrupper = Objects.requireNonNull(tillhorBehorighetsgrupper, "tillhorBehorighetsgrupper can't be null");
      this.avserOrganisationsenhet = Objects.requireNonNull(avserOrganisationsenhet, "avserOrganisationsenhet can't be null");
      this.harYrkesroll = Objects.requireNonNull(harYrkesroll, "harYrkesroll can't be null");
      this.tillhorTeam = Objects.requireNonNull(tillhorTeam, "tillhorTeam can't be null");
    }
}
