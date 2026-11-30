package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;

import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.Objects;

@Getter
@Setter
@SuperBuilder
public sealed abstract class Basuppgift implements DataModel permits Uppgift, Tjansteanteckning
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private ZonedDateTime skapadTS;
    @NonNull
    private IDTyp utforare;
    @NonNull
    private Handlaggning utforsIHandlaggning;

    public Basuppgift( @NonNull UUID id, int version, @NonNull ZonedDateTime skapadTS, @NonNull IDTyp utforare,
                       @NonNull Handlaggning utforsIHandlaggning )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.skapadTS = Objects.requireNonNull( skapadTS, "skapadTS can't be null" );
        this.utforare = Objects.requireNonNull( utforare, "utforare can't be null" );
        this.utforsIHandlaggning = Objects.requireNonNull( utforsIHandlaggning, "utforsIHandlaggning can't be null" );
    }

    protected Basuppgift()
    {
    }
}
