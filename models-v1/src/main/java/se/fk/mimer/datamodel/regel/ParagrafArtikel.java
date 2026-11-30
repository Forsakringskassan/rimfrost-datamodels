package se.fk.mimer.datamodel.regel;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public non-sealed class ParagrafArtikel extends Lagrum
{
    public ParagrafArtikel( @NonNull UUID id, @NonNull String paragrafArtikelId,
                            String paragrafArtikelNamn,
                            String paragrafBeskrivning, @NonNull String avdelningNamn, String underavdelningNamn,
                            @NonNull String rubrik, String underrubrik, String referensTillAnnanForfattning,
                            @NonNull ZonedDateTime paragrafGiltigFrom, ZonedDateTime paragrafGiltigTom )
    {
        super( id );
        this.paragrafArtikelId = Objects.requireNonNull( paragrafArtikelId, "paragrafArtikelId, can't be null" );
        if( paragrafArtikelId.isBlank() )
        {
            throw new IllegalArgumentException( "paragrafArtikelId can't be blank" );
        }
        this.paragrafArtikelNamn = Objects.requireNonNull( paragrafArtikelNamn, "paragrafArtikelNamn, can't be null" );
        if( this.paragrafArtikelNamn.isBlank() )
        {
            throw new IllegalArgumentException( "paragrafArtikelNamn can't be blank" );
        }
        this.paragrafBeskrivning = Objects.requireNonNull( this.paragrafBeskrivning, "paragraBeskrivning, can't be " +
                "null" );
        if( this.paragrafBeskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "paragraBeskrivning can't be blank" );
        }
        this.avdelningNamn = Objects.requireNonNull( avdelningNamn, "avdelningNamn, can't be null" );
        if( avdelningNamn.isBlank() )
        {
            throw new IllegalArgumentException( "avdelningNamn can't be blank" );
        }
        this.rubrik = Objects.requireNonNull( rubrik, "rubrik, can't be null" );
        if( rubrik.isBlank() )
        {
            throw new IllegalArgumentException( "rubrik can't be blank" );
        }
        this.paragrafGiltigFrom = Objects.requireNonNull( paragrafGiltigFrom, "paragrafGiltigFrom, can't be null" );
        this.referensTillAnnanForfattning = referensTillAnnanForfattning;
        this.paragrafBeskrivning = paragrafBeskrivning;
        this.underavdelningNamn = underavdelningNamn;
        this.underrubrik = underrubrik;
        this.paragrafGiltigTom = paragrafGiltigTom;

    }

    @NonNull
    private String paragrafArtikelId;
    @NonNull
    private String paragrafArtikelNamn;
    @NonNull
    private String paragrafBeskrivning;
    @NonNull
    private String avdelningNamn;
    private String underavdelningNamn;
    @NonNull
    private String rubrik;
    private String underrubrik;
    private String referensTillAnnanForfattning;
    @NonNull
    private ZonedDateTime paragrafGiltigFrom;
    private ZonedDateTime paragrafGiltigTom;

    public Optional<String> getUnderavdelningNamn()
    {
        return Optional.ofNullable( underavdelningNamn );
    }

    public Optional<String> getUnderrubrik()
    {
        return Optional.ofNullable( underrubrik );
    }

    public Optional<String> getReferensTillAnnanForfattning()
    {
        return Optional.ofNullable( referensTillAnnanForfattning );
    }

    public Optional<ZonedDateTime> getParagrafGiltigTom()
    {
        return Optional.ofNullable( paragrafGiltigTom );
    }
}
