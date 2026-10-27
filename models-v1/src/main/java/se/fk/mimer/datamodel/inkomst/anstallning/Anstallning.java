package se.fk.mimer.datamodel.inkomst.anstallning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Anstallning implements DataModel
{
    private UUID id;
    private int version;
    private int anstallninggradProcent;
    private ZonedDateTime forstaAnstallningsdag;
    private ZonedDateTime sistaAnstallningsdag;
    private Organisationer harAvtalMedOrganisation;
    private FysiskPerson avserFysiskPerson;
    private Yrkesroll avserRoll;

    public Anstallning(UUID id, ZonedDateTime forstaAnstallningsdag, Organisationer harAvtalMedOrganisation, FysiskPerson avserFysiskPerson, Yrkesroll avserRoll)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.forstaAnstallningsdag = Objects.requireNonNull(forstaAnstallningsdag, "forstaAnstallningsdag can't be null");
        this.harAvtalMedOrganisation = Objects.requireNonNull(harAvtalMedOrganisation, "harAvtalMedOrganisation can't be null");
        this.avserFysiskPerson = Objects.requireNonNull(avserFysiskPerson, "avserFysiskPerson can't be null");
        this.avserRoll = Objects.requireNonNull(avserRoll, "avserRoll can't be null");
    }

    public Optional<ZonedDateTime> getSistaAnstallningsdag()
    {
        return Optional.ofNullable( sistaAnstallningsdag );
    }
}
