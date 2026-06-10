package se.fk.mimer.datamodel.referensdata.forman;

import com.fasterxml.uuid.Generators;
import lombok.Getter;

import java.util.UUID;

@Getter
public enum Ingangstyper
{
    // SJP
    ANSOKA_OM_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-sjukpenning", 1, "Ansöka om sjukpenning", "ansoka-om-sjukpenning"),
    ANSOKA_OM_KOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-kostnadsersattning", 1, "Ansöka om kostnadsersättning", "ansoka-om-kostnadsersattning" ),
    ANSOKA_OM_FOREBYGGANDE_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-forebyggande-sjukpenning", 1, "Ansöka om förebyggande sjukpenning", "ansoka-om-forebyggande-sjukpenning" ),

    // FP
    ANSOKA_OM_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-foraldrapenning", 1, "Ansöka om föräldrapenning", "ansoka-om-foraldrapenning" ),
    GE_BORT_DAGAR(  "https://data.sfa.se/fk/fk-arende/ingangstyper/ge-bort-dagar", 1, "Ge bort dagar", "ge-bort-dagar" ),

    // BSP
    BIDRAGSSPARR( "https://data.sfa.se/fk/fk-arende/ingangstyper/bsp", 1, "Bidragsspärr", "bsp");

    Ingangstyper( String id, int version, String namn, String kod)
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


