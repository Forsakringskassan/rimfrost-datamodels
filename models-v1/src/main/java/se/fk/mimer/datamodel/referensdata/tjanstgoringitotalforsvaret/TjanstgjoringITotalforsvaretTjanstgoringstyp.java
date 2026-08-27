package se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum TjanstgjoringITotalforsvaretTjanstgoringstyp
{

    GRUNDUTBILDNING("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/tjanstgoringstyper/grundutbildning", 1, "Grundutbildning", "grundutbildning"),
    REPETITIONSUTBILDNING("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/tjanstgoringstyper/repetitionsutbildning", 1, "Repetitionsutbildning", "repetitionsutbildning"),
    HEMVARNSTJANST("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/tjanstgoringstyper/hemvarnstjanst", 1, "Hemvärnstjänst", "hemvarnstjanst"),
    KRIGSTJANST("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/tjanstgoringstyper/krigstjanst", 1, "Krigstjänst", "krigstjanst"),
    TJANSTGORING_UTOVER_GRUNDUTBILDNING("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/tjanstgoringstyper/tjanstgoring-utover-grundutbildning", 1, "Tjänstgöring utöver grundutbildning", "tjanstgoring-utover-grundutbildning");

    TjanstgjoringITotalforsvaretTjanstgoringstyp( String id, int version, String namn, String kod )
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
    public static TjanstgjoringITotalforsvaretTjanstgoringstyp fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
