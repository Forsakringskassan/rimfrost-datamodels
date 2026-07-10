package se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat ( shape = JsonFormat.Shape.OBJECT )
public enum Berakningsgrunder
{
    BEDOMD_INKOMST( "https://data.sfa.se/fk/fk-arende/berakningsgrunder/bedomd-inkomst", 1, "Bedömd inkomst", "bedomd-inkomst"),
    INKOMSTBASERAD_AKASSA( "https://data.sfa.se/fk/fk-arende/berakningsgrunder/inkomstbaserad-akassa", 1, "Inkomstbaserad A-kassa", "inkomstbaserad-akassa"),
    ARBETSBASERAD_AKASSA( "https://data.sfa.se/fk/fk-arende/berakningsgrunder/arbetsbaserad-akassa", 1, "Arbetsbaserad A-kassa", "arbetsbaserad-akassa"),
    SJUKPENNINGGRUNDANDE_INKOMST_A("https://data.sfa.se/fk/fk-arende/berakningsgrunder/sgi-a", 1, "Sjukpenninggrundande inkomst A", "sgi-a"),
    SJUKPENNINGGRUNDANDE_INKOMST_B("https://data.sfa.se/fk/fk-arende/berakningsgrunder/sgi-a", 1, "Sjukpenninggrundande inkomst B", "sgi-b");

    Berakningsgrunder(String id, int version, String namn, String kod )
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
    public static Berakningsgrunder fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
