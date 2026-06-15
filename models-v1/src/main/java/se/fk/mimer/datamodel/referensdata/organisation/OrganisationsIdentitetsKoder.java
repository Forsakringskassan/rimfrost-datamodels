package se.fk.mimer.datamodel.referensdata.organisation;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import se.fk.mimer.datamodel.exceptions.MimerModelsException;

import java.util.Arrays;

@Getter
@JsonFormat( shape = JsonFormat.Shape.OBJECT )
public enum OrganisationsIdentitetsKoder
{
    ORGANISATIONSNUMMER("https://data.sfa.se/fk/bolagsverket/organisationsidentitetskoder/organisationsnummer", 1, "Organisationsnummer", "organisationsnummer"),
    IDENTITETSBETECKNING_PERSON("https://data.sfa.se/fk/bolagsverket/organisationsidentitetskoder/identitetsbeteckning-person", 1, "Identitetsbeteckning person", "identitetsbeteckning-person"),
    UTLANDS_IDENTITETSBETECKNING("https://data.sfa.se/fk/bolagsverket/organisationsidentitetskoder/utlands-identitetsbeteckning", 1, "Utlands identitetsbeteckning", "utlands-identitetsbeteckning");

    OrganisationsIdentitetsKoder(String id, int version, String namn, String kod)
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
    public static OrganisationsIdentitetsKoder fromKod( @JsonProperty("kod") String kod )
    {
        return Arrays.stream( values() )
                .filter( a -> a.kod.equals( kod ) )
                .findFirst()
                .orElseThrow( () -> new MimerModelsException( "Inget värde för koden: " + kod ) );
    }
}
