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
public non-sealed class Stycke extends Lagrum
{
    public Stycke( @NonNull UUID id, String styckeBeskrivning,
                   String referensTillAnnanForfattning )
    {
        super( id );
        this.styckeBeskrivning = Objects.requireNonNull( styckeBeskrivning, "styckeBeskrivning can't be null" );
        if( styckeBeskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "styckeBeskrivning can't be null" );
        }
        this.referensTillAnnanForfattning = referensTillAnnanForfattning;
    }

    @NonNull
    private String styckeBeskrivning;
    private String referensTillAnnanForfattning;

    public Optional<String> getReferensTillAnnanForfattning()
    {
        return Optional.ofNullable( referensTillAnnanForfattning );
    }
}
