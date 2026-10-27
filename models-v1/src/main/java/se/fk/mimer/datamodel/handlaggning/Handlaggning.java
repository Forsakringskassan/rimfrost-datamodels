package se.fk.mimer.datamodel.handlaggning;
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
    private UUID id;
    private int version;
    private Handlaggningsspecifikation avserHandlaggningsspecifikation;
    private Anvandare avserBesvarAvAnvandare;
    private HandlaggningsIDTyp handlaggningsIDTyp;
    private String handlaggningsIdVarde;
    private ZonedDateTime skapadTS;
    private ZonedDateTime avslutadTS;

    public Optional<Anvandare> getAvserBesvarAvAnvandare()
    {
        return Optional.ofNullable( avserBesvarAvAnvandare );
    }

    public Optional<String> getHandlaggningsIdVarde()
    {
        return Optional.ofNullable( handlaggningsIdVarde );
    }

    public Optional<ZonedDateTime> getAvslutadTS()
    {
        return Optional.ofNullable( avslutadTS );
    }

    public Handlaggning( UUID id, int version, Handlaggningsspecifikation avserHandlaggningsspecifikation, HandlaggningsIDTyp handlaggningsIDTyp, String handlaggningsIdVarde, ZonedDateTime skapadTS)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.version = version;
        this.avserHandlaggningsspecifikation = Objects.requireNonNull(avserHandlaggningsspecifikation, "avserHandlaggningsspecifikation can't be null");
        this.handlaggningsIDTyp = Objects.requireNonNull( handlaggningsIDTyp, "handlaggningsIdTyp can't be null");
        this.handlaggningsIdVarde = Objects.requireNonNull(handlaggningsIdVarde, "handlaggningsIdVarde can't be null");
        if(handlaggningsIdVarde.isBlank())
        {
            throw new IllegalArgumentException("handlaggningsIdVarde can't be blank");
        }
        this.skapadTS = Objects.requireNonNull(skapadTS, "skapadTS can't be null");
    }
}
