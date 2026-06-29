package se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Stallningstagandetyper
{
    ARBETSFORMAGA("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/arbetsformaga",1,"Arbetsförmåga", "arbetsformaga"),
    FTH("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/fth",1, "FTH", "fth"),
    INKOMST_XX("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/inkomst-xx",1, "Inkomst XX", "inkomst-xx"),
    BOENDEKOSTNAD("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/boendekostnad",1, "Boendekostnad", "boendekostnad"),
    FORSORJNINGSKOSTNAD("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/forsorjningskostnad",1, "Försörjningskostnad", "forsorjningskostnad"),
    KVALIFICERING_TILL_SOCIALFORSAKRINGSBALKEN("https://data.sfa.se/fk/fk-arende/stallningstagandetyper/kvalificering-till-socialforsakringsbalken",1, "Kvalificering till Socialförsäkringsbalken", "kvalificering-till-socialforsakringsbalken");

    Stallningstagandetyper( String id, int version, String namn, String kod )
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
    public static Stallningstagandetyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
    }
