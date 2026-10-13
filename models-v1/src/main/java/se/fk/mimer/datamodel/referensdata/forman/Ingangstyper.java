package se.fk.mimer.datamodel.referensdata.forman;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Ingangstyper
{
    // SJP
    ANSOKA_OM_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-sjukpenning", 1, "Ansöka om " +
            "sjukpenning", "ansoka-om-sjukpenning", Produkttyper.SJUKPENNING ),
    ANSOKA_OM_KOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-kostnadsersattning", 1,
            "Ansöka om kostnadsersättning", "ansoka-om-kostnadsersattning", Produkttyper.SJUKPENNING ),
    ANSOKA_OM_FOREBYGGANDE_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-forebyggande" +
            "-sjukpenning", 1, "Ansöka om förebyggande sjukpenning", "ansoka-om-forebyggande-sjukpenning",
            Produkttyper.SJUKPENNING ),

    // FP
    ANSOKA_OM_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-foraldrapenning", 1, "Ansöka " +
            "om föräldrapenning", "ansoka-om-foraldrapenning", Produkttyper.FORALDRAPENNING ),
    GE_BORT_DAGAR( "https://data.sfa.se/fk/fk-arende/ingangstyper/ge-bort-dagar", 1, "Ge bort dagar", "ge-bort-dagar"
            , Produkttyper.FORALDRAPENNING ),

    //NSP
    ANSOKA_OM_NARSTAENDEPENNING( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansoka-om-narstaendepenning", 1, "Ans" +
            "öka om " +
            "närståendepenning", "ansoka-om-narstaendepenning", Produkttyper.NARSTAENDEPENNING ),

    // BSP
    BIDRAGSSPARR( "https://data.sfa.se/fk/fk-arende/ingangstyper/bsp", 1, "Bidragsspärr", "bsp",
            Produkttyper.BIDRAGSSPARR ),

    // FTT
    FA_DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/ingangstyper/fa-dagpenning-till" +
            "-totalforsvarspliktiga", 1, "Få dagpenning till totaförsvarspliktiga", "fa-dagpenning-till" +
            "-totalforsvarspliktiga", Produkttyper.DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA ),
    ANSOK_OM_NARINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansok-om" +
            "-naringsbidrag-till-totalforsvarspliktiga", 1, "Ansök om Näringsbidrag till totalförsvarspliktiga",
            "ansok-om-naringsbidrag-till-totalforsvarspliktiga",
            Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA ),
    ANSOK_OM_FAMILJEPENNING_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansok-om" +
            "-familjepenning-till-totalforsvarspliktiga", 1, "Ansök om Familjepenning till totalförsvarspliktiga",
            "ansok-om-familjepenning-till-totalforsvarspliktiga",
            Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA ),
    ANSOK_OM_BOSTADSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/ingangstyper/ansok-om" +
            "-bostadsbidrag-till-totalforsvarspliktiga", 1, "Ansök om Bostadsbidrag till totalförsvarspliktiga",
            "ansok-om-bostadsbidrag-till-totalforsvarspliktiga",
            Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA ),
    FA_BEGRAVNINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/ingangstyper/fa" +
            "-begravningsbidrag-till-totalforsvarspliktiga", 1, "Få Begravningsbidrag till totalförsvarspliktiga",
            "fa-begravningsbidrag-till-totalforsvarspliktiga", Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA );


    Ingangstyper( String id, int version, String namn, String kod, Produkttyper avserProdukttyp )
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
        this.avserProdukttyp = avserProdukttyp;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
    private final Produkttyper avserProdukttyp;

    @JsonCreator
    public static Ingangstyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}


