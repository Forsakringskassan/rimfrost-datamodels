package se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr;

import lombok.Getter;

@Getter
public enum Bidragssparrstyper
{
    AKTIVITETSERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/aktivitets-ersattning", 1, "Aktivitets ersättning",
            "aktivitets-ersattning" ),
    ARBETSHJALPMEDEL( "https://data.sfa.se/fk/fk-arende/bsptyper/arbetshjalpmedel", 1, "Arbetshjälpmedel",
            "arbetshjalpmedel" ),
    ARBETSSKADEERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/arbetsskadade-ersattningar", 1, "Arbetsskadade " +
            "ersättningar", "arbetsskadade-ersattningar" ),
    ASSISTANSERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/assistans-ersattning", 1, "Assistans ersättning",
            "assistans-ersattning" ),
    BARNBIDRAG( "https://data.sfa.se/fk/fk-arende/bsptyper/barnbidrag", 1, "Barnbidrag", "barnbidrag" ),
    BILSTOD( "https://data.sfa.se/fk/fk-arende/bsptyper/bilstod", 1, "Bilstöd", "bilstod" ),
    BOENDETILLAGG( "https://data.sfa.se/fk/fk-arende/bsptyper/boendetillagg", 1, "Boendetillagg", "boendetillagg" ),
    BOSTADSBIDRAG( "https://data.sfa.se/fk/fk-arende/bsptyper/bostadsbidrag", 1, "Bostadsbidrag", "bostadsbidrag" ),
    BOSTADSTILLAGG( "https://data.sfa.se/fk/fk-arende/bsptyper/bostadstillagg", 1, "Bostadstillagg", "bostadstillagg" ),
    FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/bsptyper/foraldrapenning", 1, "Föräldrapenning", "foraldrapenning" ),
    GRAVIDITETSPENNING( "https://data.sfa.se/fk/fk-arende/bsptyper/graviditetspenning", 1, "Graviditetspenning",
            "graviditetspenning" ),
    MERKOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/merkostnadsersattning", 1, "Merkostnadsersattning",
            "merkostnadsersattning" ),
    NARSTAENDEPENNING( "https://data.sfa.se/fk/fk-arende/bsptyper/narstaendepenning", 1, "Narstaendepenning",
            "narstaendepenning" ),
    OMVARDNADSBIDRAG( "https://data.sfa.se/fk/fk-arende/bsptyper/omvardnadsbidrag", 1, "Omvårdnadsbidrag",
            "omvardnadsbidrag" ),
    SJUKERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/sjukersattning", 1, "Sjukersättning", "sjukersattning" ),
    SMITTBARARERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/smittbararersattning", 1, "Smittbärarersättning",
            "smittbararersattning" ),
    STATLIGT_PERSONSKADESKYDD( "https://data.sfa.se/fk/fk-arende/bsptyper/statligt-personskadeskydd", 1, "Statligt " +
            "personskadeskydd", "statligt-personskadeskydd" ),
    TILLFALLIG_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/bsptyper/tillfallig-foraldrapenning", 1, "Tillfällig " +
            "föräldrapenning", "tillfallig-foraldrapenning" ),
    UNDERHALLSSTOD( "https://data.sfa.se/fk/grofk-arende/bsptyper/underhallsstod", 1, "Underhållsstöd", "underhallsstod" ),
    REHABILITERINGSSERSATTNING( "https://data.sfa.se/fk/fk-arende/bsptyper/rehabilitetsersattning", 1, "Rehabilitetsersättning"
            , "rehabilitetsersattning" ),
    REHABILITERINGSSPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/bsptyper/rehabilitetspenning-i-sarskilda-fall"
            , 1, "Rehabilitetspenning i särskilda fall", "rehabilitetspenning-i-sarskilda-fall" ),
    REHABILITERINGSSPENNING_FRAN_ARBETSSKADE_FORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/bsptyper/rehabilitetspenning-fran" +
            "-arbetsskadade-forsakringen", 1, "Rehabilitetspenning från arbetsskadade försäkringen",
            "rehabilitetspenning-fran-arbetsskadade-forsakringen" ),
    KAPITEL_27_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/bsptyper/sjukpenning", 1, "Sjukpenning enligt paragraf " +
            "27", "sjukpenning" ),
    SJUKPENNING_I_SARSKILDA_FALL( "https://data.sfa.se/fk/fk-arende/bsptyper/sjukpenning-i-sarskilda-fall", 1,
            "Sjukpenning i särskilda fall", "sjukpenning-i-sarskilda-fall" ),
    SJUKPENNING_ENLIGT_STATLIGA_PERSONSKADESKYDDET( "https://data.sfa.se/fk/fk-arende/bsptyper/sjukpenning-enligt-statliga" +
            "-personskadeskyddet", 1, "Sjukpenning enligt statliga personskadeskyddet", "sjukpenning-enligt-statliga" +
            "-personskadeskyddet" ),
    SJUKPENNING_FRAN_ARBETSSKADEFORSAKRINGEN( "https://data.sfa.se/fk/fk-arende/bsptyper/sjukpenning-fran" +
            "-arbetsskadeforsakringen", 1, "Sjukpenning enligt arbetsskadeförsäkringen", "sjukpenning-fran" +
            "-arbetsskadeforsakringen" );

    Bidragssparrstyper( String id, int version, String namn, String kod )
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
