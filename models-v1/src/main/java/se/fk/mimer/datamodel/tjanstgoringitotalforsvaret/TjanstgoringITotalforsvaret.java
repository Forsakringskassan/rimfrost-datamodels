package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretLivscykelstatus;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretOrdertyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretPlikttyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgjoringITotalforsvaretTjanstgoringstyp;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class TjanstgoringITotalforsvaret
{
    private UUID id;
    private int version;
    private FysiskPerson avserPerson;
    private TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret;
    private TjanstgjoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp;
    private TjanstgjoringITotalforsvaretPlikttyp plikttyp;
    private TjanstgjoringITotalforsvaretOrdertyp ordertyp;
    private TjanstgjoringITotalforsvaretLivscykelstatus livscykelstatus;
    private ZonedDateTime tjanstgoringFrom;
    private ZonedDateTime tjanstgoringTom;
    private Organisationsenhet avserOrganisationsenhet;

    public TjanstgoringITotalforsvaret(
            UUID id,
            int version,
            FysiskPerson avserPerson,
            TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret,
            TjanstgjoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp,
            TjanstgjoringITotalforsvaretPlikttyp plikttyp,
            TjanstgjoringITotalforsvaretOrdertyp ordertyp,
            TjanstgjoringITotalforsvaretLivscykelstatus livscykelstatus,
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
