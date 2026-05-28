package se.fk.mimer.datamodel.referensdata.forman;

import lombok.Getter;

@Getter
public enum Produkttyper
{
    SJUKPENNING( "https://data.sfa.se/fk/gron/produkttyper/sjukpenning", 1, "Sjukpenning","sjukpenning" ),
    REHABILITERINGSERSATTNING( "https://data.sfa.se/fk/gron/produkttyper/rehabilitetsersattning", 1, "Rehabilitetsersättning","rehabilitetsersattning\"" ),
    FOREBYGGANDE_SJUKPENNING( "https://data.sfa.se/fk/gron/produkttyper/forebyggande-sjukpenning", 1, "Förebyggande sjukpenning","forebyggande-sjukpenning" ),
    BOSTADSBIDRAG( "https://data.sfa.se/fk/gron/produkttyper/bostadsbidrag", 1, "Bostadsbidrag","bostadsbidrag" ),
    TILLFALLIG_FORALDRAPENNING( "https://data.sfa.se/fk/gron/produkttyper/tillfallig-foraldrapenning", 1, "Tillfällig föräldrapenning","tillfallig-foraldrapenning" ),
    FORALDRAPENNING( "https://data.sfa.se/fk/gron/produkttyper/foraldrapenning", 1, "Föräldrapenning","foraldrapenning" ),
    UNDERHALLSSTOD( "https://data.sfa.se/fk/gron/produkttyper/underhallsstod", 1, "Underhållsstöd","underhallsstod" ),
    GEMENSAM( "https://data.sfa.se/fk/gron/produkttyper/gemensam", 1, "Gemensam produkt","gemensam" );

    Produkttyper( String id, int version, String namn, String kod)
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
}
