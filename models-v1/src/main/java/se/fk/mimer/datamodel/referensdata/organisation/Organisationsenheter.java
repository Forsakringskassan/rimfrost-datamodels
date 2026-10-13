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
    FORSAKRINGSKASSAN ( "https://data.sfa.se/fk/fk-arende/organisationsenheter/forsakringskassan", 1, "Forsäkringskassan", "forsakringskassan", Organisationer.FORSAKRINGSKASSAN ),
    NATIONELL_TANDVARD_INTERNATIONELL_VARD_OCH_ARBETSMARKNADSSTOD("https://data.sfa.se/fk/fk-arende/organisationsenheter/na",
            1, "Nationell tandvård, internationell vård och arbetsmarknadsstöd", "na", Organisationer.FORSAKRINGSKASSAN );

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
