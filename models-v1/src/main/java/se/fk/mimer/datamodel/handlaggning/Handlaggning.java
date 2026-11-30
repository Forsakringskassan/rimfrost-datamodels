package se.fk.mimer.datamodel.handlaggning;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.anvandare.Anvandare;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Handlaggning implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private Handlaggningsspecifikation avserHandlaggningsspecifikation;
    private Anvandare avserBesvarAvAnvandare;
    @NonNull
    private HandlaggningsIDTyp handlaggningsIDTyp;
    @NonNull
    private String handlaggningsIdVarde;
    @NonNull
    private ZonedDateTime skapadTS;
    private ZonedDateTime avslutadTS;

    public Optional<Anvandare> getAvserBesvarAvAnvandare()
    {
        return Optional.ofNullable( avserBesvarAvAnvandare );
    }

    public Optional<ZonedDateTime> getAvslutadTS()
    {
        return Optional.ofNullable( avslutadTS );
    }

    public Handlaggning( @NonNull UUID id, int version,
                         @NonNull Handlaggningsspecifikation avserHandlaggningsspecifikation,
                         @NonNull HandlaggningsIDTyp handlaggningsIDTyp, @NonNull String handlaggningsIdVarde,
                         @NonNull ZonedDateTime skapadTS )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.avserHandlaggningsspecifikation = Objects.requireNonNull( avserHandlaggningsspecifikation,
                "avserHandlaggningsspecifikation can't be null" );
        this.handlaggningsIDTyp = Objects.requireNonNull( handlaggningsIDTyp, "handlaggningsIdTyp can't be null" );
        this.handlaggningsIdVarde = Objects.requireNonNull( handlaggningsIdVarde, "handlaggningsIdVarde can't be " +
                "null" );
        if( handlaggningsIdVarde.isBlank() )
        {
            throw new IllegalArgumentException( "handlaggningsIdVarde can't be blank" );
        }
        this.skapadTS = Objects.requireNonNull( skapadTS, "skapadTS can't be null" );
    }
}
