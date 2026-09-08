package se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum StallningstagnaKostnadstyper
{
    BOENDEKOSTNAD("https://data.sfa.se/fk/fk-arende/stallningstagnakostnadstyper/boendekostnad", 1, "Boendekostnad", "boendekostnad"),
    FORSORJNINGSKOSTNAD("https://data.sfa.se/fk/fk-arende/stallningstagnakostnadstyper/forsorjningskostnad", 1, "Försörjningskostnad", "forsorjningskostnad");

    StallningstagnaKostnadstyper( String id, int version, String namn, String kod )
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
    public static StallningstagnaKostnadstyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
