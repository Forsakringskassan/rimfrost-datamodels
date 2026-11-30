package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;
import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Persontyp avserPerson;
    private TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret;
    @NonNull
    private TjanstgoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp;
    @NonNull
    private TjanstgoringITotalforsvaretPlikttyp plikttyp;
    @NonNull
    private TjanstgoringITotalforsvaretOrdertyp ordertyp;
    @NonNull
    private TjanstgoringITotalforsvaretLivscykelstatus livscykelstatus;
    @NonNull
    private ZonedDateTime tjanstgoringFrom;
    @NonNull
    private ZonedDateTime tjanstgoringTom;
    @NonNull
    private Organisationsenhet avserOrganisationsenhet;

    public TjanstgoringITotalforsvaret(
            @NonNull UUID id,
            int version,
            @NonNull Persontyp avserPerson,
            TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret,
            @NonNull TjanstgoringITotalforsvaretTjanstgoringstyp tjanstgoringstyp,
            @NonNull TjanstgoringITotalforsvaretPlikttyp plikttyp,
            @NonNull TjanstgoringITotalforsvaretOrdertyp ordertyp,
            @NonNull TjanstgoringITotalforsvaretLivscykelstatus livscykelstatus,
            @NonNull ZonedDateTime tjanstgoringFrom,
            @NonNull ZonedDateTime tjanstgoringTom,
            @NonNull Organisationsenhet avserOrganisationsenhet
    )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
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
                "can't be null" );
    }

    public Optional<TjanstgoringITotalforsvaret> getTjanstgoringITotalforsvaret()
    {
        return Optional.ofNullable( ersatterTjanstgoringITotalforsvaret );
    }
}
