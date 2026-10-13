package se.fk.mimer.datamodel.referensdata.forman;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationsenheter;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Produkttyper
{
    SJUKPENNING( "https://data.sfa.se/fk/fk-arende/produkttyper/sjukpenning", 1, "Sjukpenning", "sjukpenning",
            Organisationsenheter.FORSAKRINGSKASSAN ),
    BIDRAGSSPARR( "https://data.sfa.se/fk/fk-arende/produkttyper/bsp", 1, "Bidragsspärr", "bsp",
            Organisationsenheter.FORSAKRINGSKASSAN ),
    REHABILITERINGSERSATTNING( "https://data.sfa.se/fk/fk-arende/produkttyper/rehabiliteringsersattning", 1,
            "Rehabiliteringsersättning", "rehabiliteringsersattning", Organisationsenheter.FORSAKRINGSKASSAN ),
    FOREBYGGANDE_SJUKPENNING( "https://data.sfa.se/fk/fk-arende/produkttyper/forebyggande-sjukpenning", 1, "F" +
            "örebyggande sjukpenning", "forebyggande-sjukpenning", Organisationsenheter.FORSAKRINGSKASSAN ),
    BOSTADSBIDRAG( "https://data.sfa.se/fk/fk-arende/produkttyper/bostadsbidrag", 1, "Bostadsbidrag", "bostadsbidrag"
            , Organisationsenheter.FORSAKRINGSKASSAN ),
    TILLFALLIG_FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/produkttyper/tillfallig-foraldrapenning", 1, "Tillf" +
            "ällig föräldrapenning", "tillfallig-foraldrapenning", Organisationsenheter.FORSAKRINGSKASSAN ),
    FORALDRAPENNING( "https://data.sfa.se/fk/fk-arende/produkttyper/foraldrapenning", 1, "Föräldrapenning",
            "foraldrapenning", Organisationsenheter.FORSAKRINGSKASSAN ),
    UNDERHALLSSTOD( "https://data.sfa.se/fk/fk-arende/produkttyper/underhallsstod", 1, "Underhållsstöd",
            "underhallsstod", Organisationsenheter.FORSAKRINGSKASSAN ),
    NARSTAENDEPENNING( "https://data.sfa.se/fk/fk-arende/produkttyper/narstaendepenning", 1, "Närståendepenning",
            "narstaendepenning", Organisationsenheter.FORSAKRINGSKASSAN ),
    DAGPENNING_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/produkttyper/dagpenning-till-totalforsvarspliktiga",
            1, "Dagpenning till totalförsvarspliktiga", "dagpenning-till-totalforsvarspliktiga", Organisationsenheter.NATIONELL_TANDVARD_INTERNATIONELL_VARD_OCH_ARBETSMARKNADSSTOD ),
    FAMILJEBIDRAG_TILL_TOTALFORSVARSPLIKTIGA( "https://data.sfa.se/fk/fk-arende/produkttyper/familjebidrag-till-totalforsvarspliktiga",
            1, "Familjebidrag till Totalförsvarspliktiga", "familjebidrag-till-totalforsvarspliktiga", Organisationsenheter.NATIONELL_TANDVARD_INTERNATIONELL_VARD_OCH_ARBETSMARKNADSSTOD ),
    GEMENSAM( "https://data.sfa.se/fk/fk-arende/produkttyper/gemensam", 1, "Gemensam produkt", "gemensam",
            Organisationsenheter.FORSAKRINGSKASSAN );

    Produkttyper( String id, int version, String namn, String kod, Organisationsenheter organisationsenhet )
    {
        this.id = id;
        this.version = version;
        this.namn = namn;
        this.kod = kod;
        this.tillhorOrganisationsenhet = organisationsenhet;
    }

    private final String id;
    private final int version;
    private final String namn;
    private final String kod;
    private final Organisationsenheter tillhorOrganisationsenhet;

    @JsonCreator
    public static Produkttyper fromKod( @JsonProperty( "kod" ) String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
