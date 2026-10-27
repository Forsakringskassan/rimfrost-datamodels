package se.fk.mimer.datamodel.regel;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class ParagrafArtikel extends Lagrum
{
    public ParagrafArtikel( UUID id, String individId, String paragrafArtikelId, String paragrafArtikelnamn,
                            String paragrafBeskrivning, String avdelningNamn, String underavdelningNamn,
                            String rubrik, String underrubrik, String referensTillAnnanForfattning,
                            ZonedDateTime paragrafGiltigFrom, ZonedDateTime paragrafGiltigTom )
    {
        super( id, individId );
        this.paragrafArtikelId = Objects.requireNonNull(paragrafArtikelId, "paragrafArtikelId, can't be null");
        if(paragrafArtikelId.isBlank())
        {
            throw new IllegalArgumentException("paragrafArtikelId can't be blank");
        }
        this.paragrafArtikelNamn = Objects.requireNonNull(paragrafArtikelNamn, "paragrafArtikelNamn, can't be null");
        if(paragrafArtikelNamn.isBlank())
        {
            throw new IllegalArgumentException("paragrafArtikelNamn can't be blank");
        }
        this.paragraBeskrivning = Objects.requireNonNull(paragraBeskrivning, "paragraBeskrivning, can't be null");
        if(paragraBeskrivning.isBlank())
        {
            throw new IllegalArgumentException("paragraBeskrivning can't be blank");
        }
        this.avdelningNamn = Objects.requireNonNull(avdelningNamn, "avdelningNamn, can't be null");
        if(avdelningNamn.isBlank())
        {
            throw new IllegalArgumentException("avdelningNamn can't be blank");
        }
        this.rubrik = Objects.requireNonNull(rubrik, "rubrik, can't be null");
        if(rubrik.isBlank())
        {
            throw new IllegalArgumentException("rubrik can't be blank");
        }
        this.referensTillAnnanForfattning = Objects.requireNonNull(referensTillAnnanForfattning, "referensTillAnnanForfattning, can't be null");
        if(referensTillAnnanForfattning.isBlank())
        {
            throw new IllegalArgumentException("referensTillAnnanForfattning can't be blank");
        }
        this.paragrafGiltigFrom = Objects.requireNonNull(paragrafGiltigFrom, "paragrafGiltigFrom, can't be null");

    }
    private String paragrafArtikelId;
    private String paragrafArtikelNamn;
    private String paragraBeskrivning;
    private String avdelningNamn;
    private String underavdelningNamn;
    private String rubrik;
    private String underrubrik;
    private String referensTillAnnanForfattning;
    private ZonedDateTime paragrafGiltigFrom;
    private ZonedDateTime paragrafGiltigTom;
}
