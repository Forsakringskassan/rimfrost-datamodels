package se.fk.mimer.datamodel.anvandare;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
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
public class Anvandare implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private IDTyp idTyp;
    @NonNull
    private Collection<ErbjudnaDatamangderClass> harErbjudnaDatamangder;
    @NonNull
    private Collection<ErbjudnaDatamangdsgrupperClass> tillhorErbjudnaDatamangdsgrupper;
    @NonNull
    private Collection<Behorighetsroll> harBehorighetsroll;
    @NonNull
    private Collection<Behorighetsgrupper> tillhorBehorighetsgrupper;
    @NonNull
    private Organisationsenhet avserOrganisationsenhet;
    @NonNull
    private Yrkesroll harYrkesroll;
    @NonNull
    private Collection<Team> tillhorTeam;

    public Anvandare( UUID id, int version, IDTyp idTyp, Collection<ErbjudnaDatamangderClass> harErbjudnaDatamangder,
                      Collection<ErbjudnaDatamangdsgrupperClass> tillhorErbjudnaDatamangdsgrupper,
                      Collection<Behorighetsroll> harBehorighetsroll,
                      Collection<Behorighetsgrupper> tillhorBehorighetsgrupper,
                      Organisationsenhet avserOrganisationsenhet, Yrkesroll harYrkesroll, Collection<Team> tillhorTeam )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.idTyp = Objects.requireNonNull( idTyp, "idTyp can't be null" );
        this.harErbjudnaDatamangder = Objects.requireNonNull( harErbjudnaDatamangder, "harErbjudnaDatamangder can't " +
                "be null" );
        this.tillhorErbjudnaDatamangdsgrupper = Objects.requireNonNull( tillhorErbjudnaDatamangdsgrupper,
                "tillhorErbjudanDatamangdsgrupper can't be null" );
        this.harBehorighetsroll = Objects.requireNonNull( harBehorighetsroll, "harBehorighetsroll can't be null" );
        this.tillhorBehorighetsgrupper = Objects.requireNonNull( tillhorBehorighetsgrupper,
                "tillhorBehorighetsgrupper can't be null" );
        this.avserOrganisationsenhet = Objects.requireNonNull( avserOrganisationsenhet, "avserOrganisationsenhet " +
                "can't be null" );
        this.harYrkesroll = Objects.requireNonNull( harYrkesroll, "harYrkesroll can't be null" );
        this.tillhorTeam = Objects.requireNonNull( tillhorTeam, "tillhorTeam can't be null" );
    }
}
