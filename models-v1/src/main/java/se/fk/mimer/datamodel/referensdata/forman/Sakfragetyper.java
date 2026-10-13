package se.fk.mimer.datamodel.referensdata.forman;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Sakfragetyper
{
    AKTIVITETSERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_AKTIVITETSERSATTNING( "https://data.sfa" +
            ".se/fk/fk-arende/sakfragetyper/aktivitetsersattning-i-form-av-garantiersattning-och" +
            "-inkomstrelaterad-aktivitetsersattning", 1, "Aktivitetsersättning i form av garantiersättning och " +
            "inkomstrelaterad aktivitetsersättning", "aktivitetsersattning-i-form-av-garantiersattning-och" +
            "-inkomstrelaterad-aktivitetsersattning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    ARBETSHJALPMEDEL( "https://data.sfa.se/fk/fk-arende/sakfragetyper/arbetshjalpmedel", 1, "Arbetshj" +
            "älpmedel", "arbetshjalpmedel", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    ARBETSSKADELIVRANTA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/arbetsskadelivranta", 1,
            "Arbetsskadelivränta", "arbetsskadelivranta", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/arbetsskadesjukpenning-for-karensdagar", 1, "Arbetsskadesjukpenning för karensdagar",
            "arbetsskadesjukpenning-for-karensdagar", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    ERSATTNING_FOR_TANDVARD( "https://data.sfa.se/fk/fk-arende/sakfragetyper/ersattning-for-tandvard", 1,
            "Ersättning för tandvård", "ersattning-for-tandvard", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SARSKILDA_HJALPMEDEL( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sarskilda-hjalpmedel", 1, "S" +
            "ärskilda hjälpmedel", "sarskilda-hjalpmedel", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKVARD_UTOMLANDS( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukvard-utomlands", 1, "Sjukvård" +
            " utomlands", "sjukvard-utomlands", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKVARD_I_SVERIGE( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukvard-i-sverige", 1, "Sjukvård" +
            " i Sverige", "sjukvard-i-sverige", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    ASSISTANSERSATTNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/assistansersattning", 1,
            "Assistansersättning", "assistansersattning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    ALLMANT_BARNBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/allmant-barnbidrag", 1, "Allmänt " +
            "barnbidrag", "allmant-barnbidrag", Produkttyper.FORALDRAPENNING, Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    FORLANGT_BARNBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/forlangt-barnbidrag", 1, "Förl" +
            "ängt barnbidrag", "forlangt-barnbidrag", Produkttyper.FORALDRAPENNING,
            Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    FLERBARNSTILLAGG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/flerbarnstillagg", 1,
            "Flerbarnstillägg", "flerbarnstillagg", Produkttyper.FORALDRAPENNING,
            Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    GRUNDBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/grundbidrag", 1, "Grundbidrag",
            "grundbidrag", Produkttyper.FORALDRAPENNING, Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    ANSKAFFNINGSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/anskaffningsbidrag", 1,
            "Anskaffningsbidrag", "anskaffningsbidrag", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    TILLAGGSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/tillaggsbidrag", 1, "Tilläggsbidrag",
            "tillaggsbidrag", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    ANPASSNINGSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/anpassningsbidrag", 1,
            "Anpassningsbidrag", "anpassningsbidrag", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    KORKORTSUTBILDNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/korkortsutbildning", 1, "K" +
            "örkortsutbildning", "korkortsutbildning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    SLUTLIG_BOSTADSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/slutlig-bostadsbidrag", 1,
            "Slutlig bostadsbidrag", "slutlig-bostadsbidrag", Produkttyper.BOSTADSBIDRAG,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    PRELIMINART_BOSTADSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/preliminart-bostadsbidrag"
            , 1, "Preliminärt bostadsbidrag", "preliminart-bostadsbidrag", Produkttyper.BOSTADSBIDRAG,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    BOSTADSTILLAGG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/bostadstillagg", 1, "Bostadstillägg",
            "bostadstillagg", Produkttyper.BOSTADSBIDRAG, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    SARSKILT_BOSTADSTILLAGG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sarskilt-bostadstillagg", 1,
            "Särskilt bostadstillägg", "sarskilt-bostadstillagg", Produkttyper.BOSTADSBIDRAG,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    MERKOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/merkostnadsersattning", 1,
            "Merkostnadsersättning", "merkostnadsersattning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    MERKOSTNADSERSATTNING_MED_GARANTINIVA( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/merkostnadsersattning-med-garantiniva", 1, "Merkostnadsersättning med garantinivå",
            "merkostnadsersattning-med-garantiniva", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    NARSTAENDEPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/narstaendepenning", 1, "Närst" +
            "åendepenning", "narstaendepenning", Produkttyper.NARSTAENDEPENNING,
            Ingangstyper.ANSOKA_OM_NARSTAENDEPENNING ),
    OMVARDNADSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/omvardnadsbidrag", 1, "Omv" +
            "årdnadsbidrag", "omvardnadsbidrag", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    FERIEOMVARDNADSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/ferieomvardnadsbidrag", 1,
            "Ferieomvårdnadsbidrag", "ferieomvardnadsbidrag", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_SJUKERSATTNING( "https://data.sfa" +
            ".se/fk/fk-arende/sakfragetyper/sjukersattning-i-form-av-garantiersattning-och" +
            "-inkomstrelaterad-sjukersattning", 1, "Sjukersättning i form av garantiersättning och inkomstrelaterad " +
            "sjukersättning",
            "sjukersattning-i-form-av-garantiersattning-och-inkomstrelaterad-sjukersattning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SMITTBARARPENNING_OCH_RESEKOSTNADSERSATTNING_TILL_SMITTBARARE( "https://data.sfa" +
            ".se/fk/fk-arende/sakfragetyper/smittbararpenning-och-resekostnadsersattning-till-smittbarare"
            , 1,
            "Smittbärarpenning och resekostnadsersattning till smittbärare", "smittbararpenning-och" +
            "-resekostnadsersattning-till-smittbarare", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    LIVRANTA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/livranta", 1, "Livränta", "livranta",
            Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    KOSTNADER_FOR_LAKARVARD( "https://data.sfa.se/fk/fk-arende/sakfragetyper/kostnader-for-lakarvard", 1,
            "Kostnader for läkarvård", "kostnader-for-lakarvard", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    KOSTNADER_FOR_SJUKVARD_I_SVERIGE( "https://data.sfa.se/fk/fk-arende/sakfragetyper/kostnader-for" +
            "-sjukvard-i-sverige", 1, "Kostnader for sjukvård i Sverige", "kostnader-for-sjukvard-i-sverige",
            Produkttyper.FORALDRAPENNING, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    TILLFALLIG_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/tillfallig" +
            "-foraldrapenning", 1
            , "Tillfällig föräldrapenning", "tillfallig-foraldrapenning", Produkttyper.FORALDRAPENNING,
            Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/foraldrapenning", 1
            , "Föräldrapenning", "foraldrapenning", Produkttyper.FORALDRAPENNING,
            Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    GRAVIDITETSPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/graviditetspenning", 1,
            "Graviditetspenning", "graviditetspenning", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    PAPPADAGAR( "https://data.sfa.se/fk/fk-arende/sakfragetyper/pappadagar", 1, "Pappadagar", "pappadagar"
            , Produkttyper.FORALDRAPENNING, Ingangstyper.ANSOKA_OM_FORALDRAPENNING ),
    UNDERHALLSSTOD( "https://data.sfa.se/fk/fk-arende/sakfragetyper/underhallsstod", 1, "Underhållsstöd",
            "underhallsstod", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    FORLANGT_UNDERHALLSSTOD( "https://data.sfa.se/fk/fk-arende/sakfragetyper/forlangt-underhallsstod", 1,
            "Förlängt underhållsstöd", "forlangt-underhallsstod", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    UTFYLLNADSBIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/utfyllnadsbidrag", 1,
            "Utfyllnadsbidrag"
            , "utfyllnadsbidrag", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    REHABILITERINGSPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/rehabilitetspenning", 1,
            "Rehabilitetspenning", "rehabilitetspenning", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SARSKILT_BIDRAG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sarskilt-bidrag", 1, "Särskilt bidrag",
            "sarskilt-bidrag", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    REHABILITETSPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE( "https://data.sfa.se/fk/fk-arende/berattigade" +
            "-sakfragetyper" +
            "/rehabilitetspenning-till-sjoman-och-arbetsgivarintrade",
            1, "Rehabilitetspenning till sjömän och arbetsgivarinträde", "rehabilitetspenning-till-sjoman-och" +
            "-arbetsgivarintrade", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    REHABILITERINGSPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/rehabilitetspenning-i-sarskilda-fall", 1, "Rehabilitetspenning i särskilda fall", "rehabilitetspenning" +
            "-i-sarskilda-fall", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    REHABILITERINGSPENNING_FRAN_ARBETSSKADEFORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/rehabilitetspenning-fran-arbetsskadeforsakringen", 1,
            "Rehabilitetspenning från arbetsskadeförsäkringen", "rehabilitetspenning-fran-arbetsskadeforsakringen",
            Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukpenning", 1, "Sjukpenning",
            "sjukpenning", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKPENNING_I_FOREBYGGANDE_SYFTE( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukpenning-i" +
            "-forebyggande-syfte", 1, "Sjukpenning i förebyggande syfte", "sjukpenning-i-forebyggande-syfte",
            Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_FOREBYGGANDE_SJUKPENNING ),
    ERSATTNING_FOR_ARBETSRESOR_ISTALLET_FOR_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/ersattning-for-arbetsresor-istallet-for-sjukpenning", 1,
            "Ersättning för arbetsresor istället för sjukpenning", "ersattning-for-arbetsresor-istallet-for" +
            "-sjukpenning", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_FOREBYGGANDE_SJUKPENNING ),
    SJUKPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/sjukpenning-till-sjoman-och-arbetsgivarintrade", 1, "Sjukpenning till sjömän och arbetsgivarinträde",
            "sjukpenning-till-sjoman-och-arbetsgivarintrade", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukpenning-i-sarskilda" +
            "-fall"
            , 1, "Sjukpenning i särskilda fall", "sjukpenning-i-sarskilda-fall", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKPENNING_I_SARSKILDA_FALL_I_FOREBYGGANDE_SYFTE( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/sjukpenning-i-sarskilda-fall-i-forebyggande-syfte", 1,
            "Sjukpenning i särskilda fall i förebyggande syfte", "sjukpenning-i-sarskilda-fall-i-forebyggande-syfte",
            Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_FOREBYGGANDE_SJUKPENNING ),
    SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/sjukpenning-enligt-statliga-personskadeskyddet", 1, "Sjukpenning enligt det statliga personskadeskyddet",
            "sjukpenning-enligt-statliga-personskadeskyddet", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    ARBETSSKADESJUKPENNING_FOR_STUDERANDE( "https://data.sfa.se/fk/fk-arende/sakfragetyper" +
            "/arbetsskadesjukpenning-for-studerande", 1, "Arbetsskadesjukpenning för studerande",
            "arbetsskadesjukpenning-for-studerande", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SARSKILD_SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET( "https://data.sfa.se/fk/fk-arende/berattigade" +
            "-sakfragetyper" +
            "/sarskild-sjukpenning-enligt-statliga-personskadeskyddet"
            , 1, "Särskild sjukpenning enligt statliga personskadeskyddet", "sarskild-sjukpenning-enligt-statliga" +
            "-personskadeskyddet", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sjukpenning" +
            "-fran" +
            "-arbetsskadeforsakringen", 1, "Sjukpenning från arbetsskadeförsäkringen", "sjukpenning-fran" +
            "-arbetsskadeforsakringen", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    BIDRAGSSKYLDIGHET( "https://data.sfa.se/fk/fk-arende/sakfragetyper/bidragsskyldighet", 1,
            "Bidragsskyldighet", "bidragsskyldighet", Produkttyper.GEMENSAM,
            Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    OVERFORING_AV_DAGAR( "https://data.sfa.se/fk/fk-arende/sakfragetyper/overforing-av-dagar", 1, "Överf" +
            "öring av dagar", "overforing-av-dagar", Produkttyper.GEMENSAM, Ingangstyper.GE_BORT_DAGAR ),
    SJUKPENNINGGRUNDANDE_INKOMST( "https://data.sfa.se/fk/fk-arende/sakfragetyper/sgi", 1,
            "Sjukpenninggrundande inkomst", "sgi", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_SJUKPENNING ),
    BOENDETILLAGG( "https://data.sfa.se/fk/fk-arende/sakfragetyper/boendetillagg", 1, "Boendetillägg",
            "boendetillagg", Produkttyper.GEMENSAM, Ingangstyper.ANSOKA_OM_KOSTNADSERSATTNING ),
    BIDRAGSSPARR( "https://data.sfa.se/fk/fk-arende/sakfragetyper/bidragssparr", 1, "Bidragsspärr", "bsp",
            Produkttyper.BIDRAGSSPARR, Ingangstyper.BIDRAGSSPARR ),

    // FTT
    DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/dagpenning-till" +
            "-totalforsvarspliktiga", 1, "Dagpenning till totalförsvarspliktiga", "dagpenning-till" +
            "-totalforsvarspliktiga", Produkttyper.DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA,
            Ingangstyper.FA_DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA ),
    NARINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/naringsbidrag-till" +
            "-totalforsvarspliktiga", 1, "Näringsbidrag till totalförsvarspliktiga", "naringsbidrag-till" +
            "-totalforsvarspliktiga", Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA,
            Ingangstyper.ANSOK_OM_NARINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA ),
    FAMILJEPENNING_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/familjepenning-till" +
            "-totalforsvarspliktiga", 1, "Familjepenning till totalförsvarspliktiga", "familjepenning-till" +
            "-totalforsvarspliktiga", Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA,
            Ingangstyper.ANSOK_OM_FAMILJEPENNING_TILL_TOTALFORSVARSPLIKTIGA ),
    BOSTADSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/bostadsbidrag-till" +
            "-totalforsvarspliktiga", 1, "Bostadsbidrag till totalförsvarspliktiga", "bostadsbidrag-till" +
            "-totalforsvarspliktiga", Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA,
            Ingangstyper.ANSOK_OM_BOSTADSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA ),
    BEGRAVNINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/sakfragetyper/begravningsbidrag" +
            "-till-totalforsvarspliktiga", 1, "Begravningsbidrag till totalförsvarspliktiga", "begravningsbidrag-till" +
            "-totalforsvarspliktiga", Produkttyper.FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA,
            Ingangstyper.FA_BEGRAVNINGSBIDRAG_TILL_TOTALFORSVARSPLIKTIGA );

    Sakfragetyper( String id, int version, String namn, String kod, Produkttyper tillhorProdukt,
                   Ingangstyper initierasAvIngang )
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
        this.tillhorProdukt = tillhorProdukt;
        this.initierasAvIngang = initierasAvIngang;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
    private final Produkttyper tillhorProdukt;
    private final Ingangstyper initierasAvIngang;

    @JsonCreator
    public static Sakfragetyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
