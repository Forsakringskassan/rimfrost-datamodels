package se.fk.mimer.datamodel.referensdata.forman;

import lombok.Getter;

@Getter
public enum Sakfragetypkategorier
{
    DAGERSATTNING( "https://data.sfa.se/fk/fk-arende/sakfragetypkategorier/dagersattning", 1, "Dagersättning", "dagersattning" ),
    KOSTNADSERSATTNING( "https://data.sfa.se/fk/fk-arende/sakfragetypkategorier/kostnadsersattning", 1, "Kostnadsersättning", "konstnadsersattning" ),
    ATGARD( "https://data.sfa.se/fk/fk-arende/sakfragetypkategorier/atgard", 1, "Åtgärd", "atgard" );

    Sakfragetypkategorier( String id, int version, String namn, String kod)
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
}
