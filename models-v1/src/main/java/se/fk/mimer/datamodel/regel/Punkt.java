package se.fk.mimer.datamodel.regel;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public non-sealed class Punkt extends Lagrum
{
    public Punkt( @NonNull UUID id, @NonNull String punktSekvens,
                  @NonNull String punktBeskrivning, String referensTillAnnanForfattning )
    {
        super( id );
        this.punktSekvens = Objects.requireNonNull( punktSekvens, "punktSekvens can't be null" );
        if( punktSekvens.isBlank() )
        {
            throw new IllegalArgumentException( "punktSekvens can't be blank" );
        }
        this.punktBeskrivning = Objects.requireNonNull( punktBeskrivning, "punktBeskrivning can't be null" );
        if( punktBeskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "punktBeskrivning can't be blank" );
        }
        this.referensTillAnnanForfattning = referensTillAnnanForfattning;
    }

    @NonNull
    private String punktSekvens;
    @NonNull
    private String punktBeskrivning;
    private String referensTillAnnanForfattning;

    public Optional<String> getReferensTillAnnanForfattning()
    {
        return Optional.ofNullable( referensTillAnnanForfattning );
    }
}
