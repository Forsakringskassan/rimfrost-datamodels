package se.fk.mimer.datamodel.referensdata.organisation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum Organisationer
{
    FORSAKRINGSKASSAN( "https://data.sfa.se/fk/bolagsverket/forsakringskassan", 1, OrganisationsFormkoder.FK, JuridiskFormkodKoder.STATLIGA_MYNDIGHETER_81, OrganisationsIdentitetsKoder.ORGANISATIONSNUMMER, "forsakringskassan");

    Organisationer( String id, int version, OrganisationsFormkoder organisationsFormkod,
                    JuridiskFormkodKoder juridiskFormkodKod, OrganisationsIdentitetsKoder organisationsIdentitetsKod,
                    String kod )
    {
        this.id = id;
        this.version = version;
        this.organisationsFormkod = organisationsFormkod;
        this.juridiskFormkodKod = juridiskFormkodKod;
        this.organisationsIdentitetsKod = organisationsIdentitetsKod;
        this.kod = kod;
    }

    private final String id;
    private final int version;
    private final OrganisationsFormkoder organisationsFormkod;
    private final JuridiskFormkodKoder juridiskFormkodKod;
    private final OrganisationsIdentitetsKoder organisationsIdentitetsKod;
    private final String kod;

    @JsonCreator
    public static Organisationer fromKod( @JsonProperty("kod") String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
