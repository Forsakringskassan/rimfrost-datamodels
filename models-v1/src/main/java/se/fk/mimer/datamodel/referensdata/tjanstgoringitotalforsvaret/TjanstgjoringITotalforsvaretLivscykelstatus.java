package se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum TjanstgjoringITotalforsvaretLivscykelstatus
{

    AKTIV("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/livscykelstatus/aktiv", 1, "Aktiv", "aktiv"),
    ANNULLERAD("https://data.sfa.se/fk/fk-arende/tjanstgoring-i-totalforsvaret/livscykelstatus/annullerad", 1, "Annullerad", "annullerad");

    TjanstgjoringITotalforsvaretLivscykelstatus( String id, int version, String namn, String kod )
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
    public static TjanstgjoringITotalforsvaretLivscykelstatus fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
