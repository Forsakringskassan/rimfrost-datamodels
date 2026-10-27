package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretLivscykelstatus;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretOrdertyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretPlikttyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretTjanstgoringstyp;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class TjanstgoringITotalforsvaret implements DataModel
{
    private UUID id;
    private int version;
    private Persontyp avserPerson;
    private TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret;
    private TjanstgoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp;
    private TjanstgoringITotalforsvaretPlikttyp plikttyp;
    private TjanstgoringITotalforsvaretOrdertyp ordertyp;
    private TjanstgoringITotalforsvaretLivscykelstatus livscykelstatus;
    private ZonedDateTime tjanstgoringFrom;
    private ZonedDateTime tjanstgoringTom;
    private Organisationsenhet avserOrganisationsenhet;

    public TjanstgoringITotalforsvaret(
            UUID id,
            int version,
            Persontyp avserPerson,
            TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret,
            TjanstgoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp,
            TjanstgoringITotalforsvaretPlikttyp plikttyp,
            TjanstgoringITotalforsvaretOrdertyp ordertyp,
            TjanstgoringITotalforsvaretLivscykelstatus livscykelstatus,
            ZonedDateTime tjanstgoringFrom,
            ZonedDateTime tjanstgoringTom,
            Organisationsenhet avserOrganisationsenhet
    )
    {
        this.id = Objects.requireNonNull( id, "id can't be blank" );
        this.version = version;
        this.avserPerson = Objects.requireNonNull( avserPerson, "avserPerson can't be blank" );
        this.ersatterTjanstgoringITotalforsvaret = ersatterTjanstgoringITotalforsvaret;

        this.tjanstgoringstyp = Objects.requireNonNull( tjanstgoringstyp, "tjanstgoringstyp can't be null" );
        this.plikttyp = Objects.requireNonNull( plikttyp, "plikttyp can't be null" );
        this.ordertyp = Objects.requireNonNull( ordertyp, "ordertyp can't be null" );
        this.livscykelstatus = Objects.requireNonNull( livscykelstatus, "livscykelstatus can't be null" );

        this.tjanstgoringFrom = Objects.requireNonNull( tjanstgoringFrom, "tjanstgoringFrom can't be blank" );
        this.tjanstgoringTom = Objects.requireNonNull( tjanstgoringTom, "tjanstgoringTom can't be blank" );
        this.avserOrganisationsenhet = Objects.requireNonNull( avserOrganisationsenhet, "avserOrganisationsenhet " +
                "can't be blank" );
    }

    public Optional<TjanstgoringITotalforsvaret> getTjanstgoringITotalforsvaret()
    {
        return Optional.ofNullable( ersatterTjanstgoringITotalforsvaret );
    }
}
