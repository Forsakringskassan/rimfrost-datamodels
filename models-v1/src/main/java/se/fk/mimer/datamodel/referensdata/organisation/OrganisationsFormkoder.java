package se.fk.mimer.datamodel.referensdata.organisation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum OrganisationsFormkoder
{
    AB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/ab", 1, "Aktiebolag", "ab" ),
    BAB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/bab", 1, "Bankaktiebolag", "bab" ),
    FAB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/fab", 1, "Föreningsaktiebolag", "fab" ),
    HB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/hb", 1, "HB", "hb" ),
    KB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/kb", 1, "KB", "kb" ),
    SE( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/se", 1, "SE", "se" ),
    SCE( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/sce", 1, "SCE", "sce" ),
    EEIG( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/eeig", 1, "EEIG", "EEIG" ),
    EGTS( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/egts", 1, "EGTS", "egts" ),
    EF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/ef", 1, "EF", "ef" ),
    BRF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/brf", 1, "Bostadsrättsförening", "brf" ),
    BF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/bf", 1, "BF", "bf" ),
    KHF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/khf", 1, "KHF", "khf" ),
    IF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/if", 1, "IF", "if" ),
    SF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/sf", 1, "SF", "SF" ),
    FVOF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/fvof", 1, "FVOF", "FVOF" ),
    VVOF( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/vvof", 1, "VVOF", "VVOF" ),
    SB( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/sb", 1, "SB", "sb" ),
    A_KASSA( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/a-kassa", 1, "Arbetslöshetskassa", "a-kassa"
    ),
    PR( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/pr", 1, "PR", "pr" ),
    ERIC( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/eric", 1, "ERIC", "eric" ),
    FK( "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/fk", 1, "Försäkringskassan", "fk" );

    OrganisationsFormkoder( String id, int version, String namn, String kod )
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
    public static OrganisationsFormkoder fromKod( @JsonProperty("kod") String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
