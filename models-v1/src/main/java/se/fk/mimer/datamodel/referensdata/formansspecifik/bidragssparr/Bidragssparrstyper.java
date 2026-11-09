package se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;

import java.util.Arrays;
import java.util.List;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Bidragssparrstyper
{
    AKTIVITETSERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/aktivitetsersattning", 1,
            "Aktivitetsersättning", "aktivitetsersattning",
            List.of( Sakfragetyper.AKTIVITETSERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_AKTIVITETSERSATTNING ) ),
    ARBETSHJALPMEDEL( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/arbetshjalpmedel", 1, "Arbetshjälpmedel",
            "arbetshjalpmedel", List.of( Sakfragetyper.ARBETSHJALPMEDEL ) ),
    ARBETSSKADEERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/arbetsskadadeersattningar", 2,
            "Arbetsskadeersättning", "arbetsskadadeersattningar", List.of( Sakfragetyper.ARBETSSKADELIVRANTA,
            Sakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR, Sakfragetyper.ERSATTNING_FOR_TANDVARD,
            Sakfragetyper.SARSKILDA_HJALPMEDEL, Sakfragetyper.SJUKVARD_UTOMLANDS, Sakfragetyper.SJUKVARD_I_SVERIGE ) ),
    ASSISTANSERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/assistansersattning", 1, "Assistansers" +
            "ättning", "assistansersattning", List.of( Sakfragetyper.ASSISTANSERSATTNING ) ),
    BARNBIDRAG( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/barnbidrag", 1, "Barnbidrag", "barnbidrag",
            List.of( Sakfragetyper.ALLMANT_BARNBIDRAG, Sakfragetyper.FORLANGT_BARNBIDRAG,
                    Sakfragetyper.FLERBARNSTILLAGG ) ),
    BILSTOD( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/bilstod", 1, "Bilstöd", "bilstod",
            List.of( Sakfragetyper.GRUNDBIDRAG, Sakfragetyper.ANSKAFFNINGSBIDRAG, Sakfragetyper.TILLAGGSBIDRAG,
                    Sakfragetyper.ANPASSNINGSBIDRAG, Sakfragetyper.KORKORTSUTBILDNING ) ),
    BOENDETILLAGG( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/boendetillagg", 2, "Boendetillägg",
            "boendetillagg", List.of( Sakfragetyper.BOENDETILLAGG ) ),
    BOSTADSBIDRAG( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/bostadsbidrag", 1, "Bostadsbidrag",
            "bostadsbidrag", List.of( Sakfragetyper.SLUTLIG_BOSTADSBIDRAG, Sakfragetyper.PRELIMINART_BOSTADSBIDRAG ) ),
    BOSTADSTILLAGG( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/bostadstillagg", 2, "Bostadstillägg",
            "bostadstillagg", List.of( Sakfragetyper.BOSTADSTILLAGG, Sakfragetyper.SARSKILT_BOSTADSTILLAGG ) ),
    FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/foraldrapenning", 1, "Föräldrapenning",
            "foraldrapenning", List.of( Sakfragetyper.FORALDRAPENNING ) ),
    GRAVIDITETSPENNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/graviditetspenning", 1,
            "Graviditetspenning", "graviditetspenning", List.of( Sakfragetyper.GRAVIDITETSPENNING ) ),
    MERKOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/merkostnadsersattning", 1,
            "Merkostnadsersättning", "merkostnadsersattning", List.of( Sakfragetyper.MERKOSTNADSERSATTNING,
            Sakfragetyper.MERKOSTNADSERSATTNING_MED_GARANTINIVA ) ),
    NARSTAENDEPENNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/narstaendepenning", 2, "Närståendepenning",
            "narstaendepenning", List.of( Sakfragetyper.NARSTAENDEPENNING ) ),
    OMVARDNADSBIDRAG( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/omvardnadsbidrag", 1, "Omvårdnadsbidrag",
            "omvardnadsbidrag", List.of( Sakfragetyper.OMVARDNADSBIDRAG, Sakfragetyper.FERIEOMVARDNADSBIDRAG ) ),
    SJUKERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/sjukersattning", 1, "Sjukersättning",
            "sjukersattning",
            List.of( Sakfragetyper.SJUKERSATTNING_I_FORM_AV_GARANTIERSATTNING_OCH_INKOMSTRELATERAD_SJUKERSATTNING ) ),
    SMITTBARARERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/smittbararersattning", 1, "Smittb" +
            "ärarersättning", "smittbararersattning",
            List.of( Sakfragetyper.SMITTBARARPENNING_OCH_RESEKOSTNADSERSATTNING_TILL_SMITTBARARE ) ),
    STATLIGT_PERSONSKADESKYDD( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/statligt-personskadeskydd", 1,
            "Statligt personskadeskydd", "statligt-personskadeskydd", List.of( Sakfragetyper.LIVRANTA,
            Sakfragetyper.KOSTNADER_FOR_LAKARVARD, Sakfragetyper.SJUKVARD_I_SVERIGE, Sakfragetyper.SJUKVARD_UTOMLANDS
            , Sakfragetyper.ARBETSSKADESJUKPENNING_FOR_KARENSDAGAR, Sakfragetyper.ERSATTNING_FOR_TANDVARD,
            Sakfragetyper.SARSKILDA_HJALPMEDEL ) ),
    TILLFALLIG_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/tillfallig-foraldrapenning", 1,
            "Tillfällig föräldrapenning", "tillfallig-foraldrapenning",
            List.of( Sakfragetyper.TILLFALLIG_FORALDRAPENNING ) ),
    UNDERHALLSSTOD( "https://data.sfa.se/fk/grofk-arende/bidragssparrstyper/underhallsstod", 1, "Underhållsstöd",
            "underhallsstod", List.of( Sakfragetyper.UNDERHALLSSTOD, Sakfragetyper.FORLANGT_UNDERHALLSSTOD,
            Sakfragetyper.UTFYLLNADSBIDRAG ) ),
    REHABILITERINGSERSATTNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/rehabiliteringsersattning", 1,
            "Rehabiliteringsersättning", "rehabiliteringsersattning", List.of( Sakfragetyper.REHABILITERINGSPENNING,
            Sakfragetyper.SARSKILT_BIDRAG, Sakfragetyper.REHABILITETSPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE ) ),
    REHABILITERINGSPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper" +
            "/rehabiliteringspenning-i-sarskilda-fall", 1, "Rehabiliteringspenning i särskilda fall",
            "rehabiliteringspenning-i-sarskilda-fall",
            List.of( Sakfragetyper.REHABILITERINGSPENNING_I_SARSKILDA_FALL ) ),
    REHABILITERINGSPENNING_FRAN_ARBETSSKADE_FORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper" +
            "/rehabiliteringspenning-fran-arbetsskadade-forsakringen", 2, "Rehabiliteringspenning från arbetsskadeförsäkringen",
            "rehabiliteringspenning-fran-arbetsskadade-forsakringen",
            List.of( Sakfragetyper.REHABILITERINGSPENNING_FRAN_ARBETSSKADEFORSAKRINGEN ) ),
    KAPITEL_27_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/sjukpenning", 2, "Sjukpenning (27 kap)",
            "sjukpenning", List.of( Sakfragetyper.SJUKPENNING,
            Sakfragetyper.SJUKPENNING_I_FOREBYGGANDE_SYFTE,
            Sakfragetyper.ERSATTNING_FOR_ARBETSRESOR_ISTALLET_FOR_SJUKPENNING,
            Sakfragetyper.SJUKPENNING_TILL_SJOMAN_OCH_ARBETSGIVARINTRADE ) ),
    SJUKPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/sjukpenning-i-sarskilda-fall", 1,
            "Sjukpenning i särskilda fall", "sjukpenning-i-sarskilda-fall",
            List.of( Sakfragetyper.SJUKPENNING_I_SARSKILDA_FALL,
                    Sakfragetyper.SJUKPENNING_I_SARSKILDA_FALL_I_FOREBYGGANDE_SYFTE ) ),
    SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/sjukpenning" +
            "-enligt-statliga-personskadeskyddet", 1, "Sjukpenning enligt statliga personskadeskyddet", "sjukpenning" +
            "-enligt-statliga" +
            "-personskadeskyddet", List.of( Sakfragetyper.SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET,
            Sakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE,
            Sakfragetyper.SARSKILD_SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET ) ),
    SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/bidragssparrstyper/sjukpenning-fran" +
            "-arbetsskadeforsakringen", 2, "Sjukpenning från arbetsskadeförsäkringen", "sjukpenning-fran" +
            "-arbetsskadeforsakringen", List.of( Sakfragetyper.SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN,
            Sakfragetyper.ARBETSSKADESJUKPENNING_FOR_STUDERANDE ) );

    Bidragssparrstyper( String id, int version, String namn, String kod, List<Sakfragetyper> avserSakfragor )
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
        this.avserSakfragor = avserSakfragor;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
    private final List<Sakfragetyper> avserSakfragor;

    @JsonCreator
    public static Bidragssparrstyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
