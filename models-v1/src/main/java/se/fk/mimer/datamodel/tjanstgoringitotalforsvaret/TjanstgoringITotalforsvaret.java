package se.fk.mimer.datamodel.tjanstgoringitotalforsvaret;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.FysiskPerson;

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
    private TjanstgoringITotalforsvaretTyp typAvTjanstgoringITotalforsvaret;
    private PlikttypForTjanstgoringITotalforsvaret plikttypForTjanstgoringITotalforsvaret;
    private TjanstgoringsstatusForTjanstgoringITotalforsvaret tjanstgoringsstatusForTjanstgoringITotalforsvaret;
    private ZonedDateTime tjanstgoringFrom;
    private ZonedDateTime tjanstgoringTom;
    private Organisationsenhet avserOrganisationsenhet;

    public TjanstgoringITotalforsvaret(UUID id, int version,  FysiskPerson avserPerson, TjanstgoringITotalforsvaret ersatterTjanstgoringITotalforsvaret, TjanstgoringITotalforsvaretTyp typAvTjanstgoringITotalforsvaret, PlikttypForTjanstgoringITotalforsvaret plikttypForTjanstgoringITotalforsvaret, TjanstgoringsstatusForTjanstgoringITotalforsvaret tjanstgoringsstatusForTjanstgoringITotalforsvaret, ZonedDateTime tjanstgoringFrom, ZonedDateTime tjanstgoringTom, Organisationsenhet avserOrganisationsenhet)
    {
        this.id = Objects.requireNonNull(id, "id can't be blank");
        this.version = version;
        this.avserPerson = Objects.requireNonNull(avserPerson, "avserPerson can't be blank");
        this.ersatterTjanstgoringITotalforsvaret = ersatterTjanstgoringITotalforsvaret;
        this.typAvTjanstgoringITotalforsvaret = typAvTjanstgoringITotalforsvaret;
        this.plikttypForTjanstgoringITotalforsvaret = plikttypForTjanstgoringITotalforsvaret;
        this.tjanstgoringsstatusForTjanstgoringITotalforsvaret = tjanstgoringsstatusForTjanstgoringITotalforsvaret;
        this.tjanstgoringFrom = Objects.requireNonNull(tjanstgoringFrom, "tjanstgoringFrom can't be blank");
        this.tjanstgoringTom = Objects.requireNonNull(tjanstgoringTom, "tjanstgoringTom can't be blank");
        this.avserOrganisationsenhet = Objects.requireNonNull(avserOrganisationsenhet, "avserOrganisationsenhet can't be blank");
    }

    public Optional<TjanstgoringITotalforsvaret> getTjanstgoringITotalforsvaret()
    {
        return Optional.ofNullable( ersatterTjanstgoringITotalforsvaret );
    }

    public Optional<PlikttypForTjanstgoringITotalforsvaret> getPlikttypForTjanstgoringITotalforsvaret()
    {
        return Optional.ofNullable( plikttypForTjanstgoringITotalforsvaret );
    }

    public Optional<TjanstgoringsstatusForTjanstgoringITotalforsvaret> getTjanstgoringsstatusForTjansgoringITotalforsvaret()
    {
        return Optional.ofNullable( tjanstgoringsstatusForTjanstgoringITotalforsvaret );
    }
}
