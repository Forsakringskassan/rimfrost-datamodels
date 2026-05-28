package se.fk.mimer.datamodel.referensdata.forman;

import com.fasterxml.uuid.Generators;
import lombok.Getter;

import java.util.UUID;

@Getter
public enum Ingangstyper
{
    // SJP
    ANSOKA_OM_SJUKPENNING( Generators.timeBasedEpochGenerator().generate(), 1, "Ansöka om sjukpenning", "SJP"),
    ANSOKA_OM_KOSTNADSERSATTNING( Generators.timeBasedEpochGenerator().generate(), 1, "Ansöka om kostnadsersättning", "SJP" ),
    ANSOKA_OM_FOREBYGGANDE_SJUKPENNING( Generators.timeBasedEpochGenerator().generate(), 1, "Ansöka om förebyggande sjukpenning", "SJP" ),

    // FP
    ANSOKA_OM_FORALDRAPENNING( Generators.timeBasedEpochGenerator().generate(), 1, "Ansöka om föräldrapenning", "FP" ),
    GE_BORT_DAGAR(  Generators.timeBasedEpochGenerator().generate(), 1, "Ge bort dagar", "FP" );

    Ingangstyper( UUID id, int version, String namn, String kod)
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
    }

    private final UUID id;
    private final int version;
    private final String namn;
    private final String kod;
}


