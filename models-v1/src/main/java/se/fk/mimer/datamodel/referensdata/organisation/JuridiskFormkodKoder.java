package se.fk.mimer.datamodel.referensdata.organisation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum JuridiskFormkodKoder
{
    AKTIEBOLAG_OVRIGA_49("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/aktiebolag-ovriga-49", 1, "Övriga Aktiebolag", "aktiebolag-ovriga-49"),
    ALLMANNA_FORSAKRINGSKASSOR_85("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/allmanna-forsakringskassor-85", 1, "Allmänna försäkringskassor", "allmanna-forsakringskassor-85"),
    ARBETSLOSHETSKASSOR_95("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/arbetsloshetskassor-95", 1, "Arbetslöshetskassor", "arbetsloshetskassor-95"),
    BANKAKTIEBOLAG_41("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/bankaktiebolag-41", 1, "Bankaktiebolag", "bankaktiebolag-41"),
    BOSTADSRATTSFORENING_53("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/bostadsrattsforening-53", 1, "Bostadsrättsförening", "bostadsrattsforening-53"),
    EKONOMISK_FORENING_51("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/ekonomisk-forening-51", 1, "Ekonomisk förening", "ekonomisk-forening-51"),
    ENKLA_BOLAG_21("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/enkla-bolag-21", 1, "Enkla bolag", "enkla-bolag-21"),
    ERIC_KONSORTIER_55("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/eric-konsortier-55", 1, "ERIC-konsortier", "eric-konsortier-55"),
    EUROPABOLAG_43("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/europabolag-43", 1, "Europabolag", "europabolag-43"),
    EUROPAKOOPERATIV_55("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/europakooperativ-55", 1, "Europakooperativ", "europakooperativ-55"),
    EUROPEISK_EKONOMISK_INTRESSEGRUPPERING_96("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/eeig-96", 1, "Europeisk ekonomisk intressegruppering", "eeig-96"),
    EUROPEISK_GRUPPERING_FOR_TERRITORIELT_SAMARBETE_55("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/egts-55", 1, "Europeisk gruppering for territorielt samarbete", "egts-55"),
    EUROPEISKA_POLITISKA_PARTIER_55("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/europeiska-politiska-partier-55", 1, "Europeiska politiska partier", "europeiska-politiska-partier-55"),
    EUROPEISKA_POLITISKA_STIFTELSER_55("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/europeiska-politiska-stiftelser-55", 1, "Europeiska politiska stiftelser", "europeiska-politiska-stiftelser-55"),
    FAMILJESTIFTELSER_71("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/familjestiftelser-71", 1, "Familjestiftelser", "familjestiftelser-71"),
    FISKEVARDSAMRADESFORENINGAR_98("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/fiskevardsamradeforeningar-98", 1, "Fiskevårdsamrådesföreningar", "fiskevardsamradeforeningar-98"),
    FORSAKRINGSAKTIEBOLAG_42("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/forakringsaktiebolag-42", 1, "Försäkringsaktiebolag", "forakringsaktiebolag-42"),
    FORSAKRINGSFORENINGAR_94("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/forsakringsforeningar-94", 1, "Försäkringsföreningar", "forsakringsforeningar-94"),
    HANDELSBOLAG_31("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/handelsbolag-31", 1, "Handelsbolag", "handelsbolag-31"),
    HYPOTEKSFORENINGAR_88("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/hypoteksforeningar-88", 1, "Hypoteksföreningar", "hypoteksforeningar-88"),
    IDEELLA_FORENINGAR_61("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/ideella-foreningar-61", 1, "Ideella föreningar", "ideella-foreningar-61"),
    KOMMANDITBOLAG_31("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/kommanditbolag-31", 1, "Kommanditbolag", "kommanditbolag-31"),
    KOMMUNALFORBUND_83("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/kommunalforbund-83", 1, "Kommunalförbund", "kommunalforbund-83"),
    KOMMUNER_82("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/kommuner-82", 1, "Kommuner", "kommuner-82"),
    KOOPERATIVA_HYRESRATTSFORENINGAR_54("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/kooperativa-hyresrattsforeningar-54", 1, "Kooperativa hyresrättsföreningar", "kooperativa-hyresrattsforeningar-54"),
    MEDLEMSBANKER_93("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/medlembanker-93", 1, "Medlemsbanker", "medlembanker-93"),
    OFFENTLIGA_KORPORATIONER_OCH_ANSTALTER_87("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/offentliga-korporationer-och-anstalter-87", 1, "Offentliga korporationer och anstalter", "offentliga-korporationer-och-anstalter-87"),
    OSKIFTADE_DODSBON_91("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/oskiftade-dodsbon-91", 1, "Oskiftade dödsbon", "oskiftade-dodsbon-91"),
    PARTREDERIER_22("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/partrederier-22", 1, "Partrederier", "partrederier-22"),
    REGIONALA_STATLIGA_MYNDIGHETER_89("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/regionala-statliga-myndigheter-89", 1, "Regionala statliga myndigheter", "regionala-statliga-myndigheter-89"),
    REGIONER_84("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/regioner-84", 1, "Regioner", "regioner-84"),
    REGISTRERADE_TROSSAMFUND_63("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/registrerade-trossamfund-63", 1, "Registrerade trossamfund", "registrerade-trossamfund-63"),
    SAMFALLIGHETSFORENINGAR_62("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/samfallighetsforeningar-62", 1, "Samfällighetsföreningar", "samfallighetsforeningar-62"),
    SPARBANKER_93("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/sparbanker-93", 1, "Sparbanker", "sparbanker-93"),
    STATLIGA_MYNDIGHETER_81("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/statliga-myndigheter-81", 1, "Statliga myndigheter", "statliga-myndigheter-81"),
    UTLANDSKA_BANKERS_FILIALER_96("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/utlandska-bankers-filialer-96", 1, "Utländska bankers filialer", "utlandska-bankers-filialer-96"),
    UTLANDSKA_FORETAGS_FILIALER_96("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/utlandska-foretags-filialer-96", 1, "Utländska företags filialer", "utlandska-foretags-filialer-96"),
    VATTENFORBUND_98("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/vattenforbund-98", 1, "Vattenförbund", "vattenforbund-98"),
    VILTVARDSOMRADESFORENINGAR_98("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/vilvardsomradesforeningar-98", 1, "Viltvårdsområdesföreningar", "vilvardsomradesforeningar-98"),
    OMSESIDIGA_FORSAKRINGSBOLAG_92("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/omsesidiga-forsakringsbolag-92", 1, "Ömsesidiga försäkringsbolag", "omsesidiga-forsakringsbolag-92"),
    OVRIGA_STIFTELSER_72("https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/ovriga-stiftelser-72", 1, "Övriga stiftelser", "ovriga-stiftelser-72");

    JuridiskFormkodKoder( String id, int version, String namn, String kod )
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

    @JsonCreator
    public static JuridiskFormkodKoder fromKod( @JsonProperty("kod") String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }

}
