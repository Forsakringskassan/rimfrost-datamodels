package se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Beloppstyper
{
    INKOMSTBASERAD("https://data.sfa.se/fk/fk-arende/beloppstyper/inkomstbaserad", 1, "Inkomstbaserad", "inkomstbaserad"),
    GRUNDBELOPP("https://data.sfa.se/fk/fk-arende/beloppstyper/grundbelopp", 1, "Grundbelopp", "grundbelopp");

    Beloppstyper( String id, int version, String namn, String kod )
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
    public static Beloppstyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
