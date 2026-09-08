package se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum StallningstagnaInkomsttyper
{
    PGI("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/pgi", 1, "PGI", "pgi"),
    BGI("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/bgi", 1, "BGI", "bgi"),
    HUSHALLSINKOMST("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/hushallsinkomst", 1, "Hushållsinkomst", "hushallsinkomst"),
    INKOMSTFORMAGA_FORE_SKATT("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/inkomstformaga-fore-skatt", 1, "Inkomstförmåga före skatt", "inkomstformaga-fore-skatt"),
    INKOMSTFORMAGA_EFTER_SKATT("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/inkomstformaga-efter-skatt", 1, "Inkomstförmåga efter skatt", "inkomstformaga-efter-skatt"),
    LIVRANTEUNDERLAG("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/livranteunderlag", 1, "Livränteunderlag", "livranteunderlag"),
    ANTAGANDEINKOMST("https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/antagandeinkomst", 1, "Antagandeinkomst", "antagandeinkomst"),
    BERAKNINGSUNDERLAG_FOR_DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA(
            "https://data.sfa.se/fk/fk-arende/stallningstagnainkomsttyper/berakningsunderlag-for-dagpenning-till-totalforsvarspliktiga",
            1, "Beräkningsunderlag för dagpenning till totalförsvarspliktiga", "berakningsunderlag-for-dagpenning-till-totalforsvarspliktiga"
    );

    StallningstagnaInkomsttyper( String id, int version, String namn, String kod )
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
    public static StallningstagnaInkomsttyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
