package se.fk.mimer.datamodel.person.adress;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Getter;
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
public non-sealed class Folkbokforingsadress extends Adress
{
    private String careOf;
    @NonNull
    private String utdelningsadress1;
    private String utdelningsadress2;
    @NonNull
    private String postnummer;
    @NonNull
    private String postort;

    public Folkbokforingsadress( UUID id, int version, String careOf, @NonNull String utdelningsadress1, String utdelningsadress2,
                                 @NonNull String postnummer, @NonNull String postort )
    {
        super( id, version );
        this.careOf = careOf;
        this.utdelningsadress1 = Objects.requireNonNull( utdelningsadress1, "utdelningsadress1 can't be null" );
        if( utdelningsadress1.isBlank() )
        {
            throw new IllegalArgumentException( "utdelningsadress1 can't be blank" );
        }
        this.utdelningsadress2 = utdelningsadress2;
        this.postnummer = Objects.requireNonNull( postnummer, "postnummer can't be null" );
        if( postnummer.isBlank() )
        {
            throw new IllegalArgumentException( "postnummer can't be blank" );
        }
        this.postort = Objects.requireNonNull( postort, "postort can't be null" );
        if( postort.isBlank() )
        {
            throw new IllegalArgumentException( "postort can't be blank" );
        }
    }

    public Optional<String> getUtdelningsadress2()
    {
        return Optional.ofNullable( utdelningsadress2 );
    }

    public Optional<String> getCareOf()
    {
        return Optional.ofNullable( careOf );
    }
}
