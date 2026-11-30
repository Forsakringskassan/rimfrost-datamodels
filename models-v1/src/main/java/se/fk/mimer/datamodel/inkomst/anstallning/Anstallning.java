package se.fk.mimer.datamodel.inkomst.anstallning;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    private int anstallninggradProcent;
    @NonNull
    private ZonedDateTime forstaAnstallningsdag;
    private ZonedDateTime sistaAnstallningsdag;
    @NonNull
    private Organisationer harAvtalMedOrganisation;
    @NonNull
    private FysiskPerson avserFysiskPerson;
    @NonNull
    private Yrkesroll avserRoll;

    public Anstallning( @NonNull UUID id, int version, int anstallninggradProcent,
                        @NonNull ZonedDateTime forstaAnstallningsdag,
                        @NonNull Organisationer harAvtalMedOrganisation, @NonNull FysiskPerson avserFysiskPerson,
                        @NonNull Yrkesroll avserRoll )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        if( anstallninggradProcent < 1 )
        {
            throw new IllegalArgumentException( "anstallningsgradProcent can't be less than 1" );
        }
        this.anstallninggradProcent = anstallninggradProcent;
        this.forstaAnstallningsdag = Objects.requireNonNull( forstaAnstallningsdag, "forstaAnstallningsdag can't be " +
                "null" );
        this.harAvtalMedOrganisation = Objects.requireNonNull( harAvtalMedOrganisation, "harAvtalMedOrganisation " +
                "can't be null" );
        this.avserFysiskPerson = Objects.requireNonNull( avserFysiskPerson, "avserFysiskPerson can't be null" );
        this.avserRoll = Objects.requireNonNull( avserRoll, "avserRoll can't be null" );
    }

    public Optional<ZonedDateTime> getSistaAnstallningsdag()
    {
        return Optional.ofNullable( sistaAnstallningsdag );
    }
}
