package se.fk.mimer.datamodel.referensdata.organisation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Organisationsenheter
{
    // Försäkringskassan
    FORSAKRINGSKASSAN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/forsakringskassan",
            1,
            "Forsäkringskassan",
            "forsakringskassan",
            Organisationer.FORSAKRINGSKASSAN
    ),
    NATIONELL_TANDVARD_INTERNATIONELL_VARD_OCH_ARBETSMARKNADSSTOD(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/na",
            1,
            "Nationell tandvård, internationell vård och arbetsmarknadsstöd",
            "na",
            Organisationer.FORSAKRINGSKASSAN
    ),
    BARN_OCH_FAMILJ(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/bf",
            1,
            "Barn och familj",
            "bf",
            Organisationer.FORSAKRINGSKASSAN
    ),
    FUNKTIONSNEDSATTNING_OCH_VARAKTIGT_NEDSATT_ARBETSFORMAGA(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/fv",
            1,
            "Funktionsnedsättning och varaktigt nedsatt arbetsförmåga",
            "fv",
            Organisationer.FORSAKRINGSKASSAN
    ),
    GEMENSAMMA_FORSAKRINGSFRAGOR(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/gf",
            1,
            "Gemensamma försäkringsfrågor",
            "gf",
            Organisationer.FORSAKRINGSKASSAN
    ),
    SJUKFORSAKRING(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/sf",
            1,
            "Sjukförsäkring",
            "sf",
            Organisationer.FORSAKRINGSKASSAN
    ),
    BIDRAGSBROTTSAVDELNINGEN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/ba",
            1,
            "Bidragsbrottsavdelningen",
            "ba",
            Organisationer.FORSAKRINGSKASSAN
    ),
    HR_AVDELNINGEN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/hr",
            1,
            "HR‑avdelningen",
            "hr",
            Organisationer.FORSAKRINGSKASSAN
    ),
    IT_AVDELNINGEN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/it",
            1,
            "IT‑avdelningen",
            "it",
            Organisationer.FORSAKRINGSKASSAN
    ),
    KOMMUNIKATIONSAVDELNINGEN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/ka",
            1,
            "Kommunikationsavdelningen",
            "ka",
            Organisationer.FORSAKRINGSKASSAN
    ),
    LEDNINGSSTOD_OCH_ANALYS(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/la",
            1,
            "Ledningsstöd och analys",
            "la",
            Organisationer.FORSAKRINGSKASSAN
    ),
    RATTSAVDELNINGEN(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/ra",
            1,
            "Rättsavdelningen",
            "ra",
            Organisationer.FORSAKRINGSKASSAN
    ),
    VERKSAMHETSSTOD(
            "https://data.sfa.se/fk/fk-arende/organisationsenheter/vs",
            1,
            "Verksamhetsstöd",
            "vs",
            Organisationer.FORSAKRINGSKASSAN
    );

    Organisationsenheter( String id, int version, String namn, String kod, Organisationer tillhorOrganisation)
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
        this.tillhorOrganisation = tillhorOrganisation;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
    private final Organisationer tillhorOrganisation;

    @JsonCreator
    public static Organisationsenheter fromKod( @JsonProperty("kod") String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
