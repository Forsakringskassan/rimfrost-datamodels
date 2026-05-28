package se.fk.mimer.datamodel.referensdata.forman;

import lombok.Getter;

@Getter
public enum AnknytandeSakfragetyper
{
    // US
    BIDRAGSSKYLDIGHET( "https://data.sfa.se/fk/gron/anknytande-sakfragetyper/bidragsskyldighet", 1, "Bidragsskyldighet", "bidragsskyldighet" ),

    // FP
    OVERFORING_AV_DAGAR( "https://data.sfa.se/fk/gron/anknytande-sakfragetyper/overforing-av-dagar", 1, "Överföring av dagar", "overforing-av-dagar" ),

    // Gemensam
    SGI ( "https://data.sfa.se/fk/gron/anknytande-sakfragetyper/sgi", 1, "Gemensam SGI", "sgi" ),
    BIDRAGSSPARR ( "https://data.sfa.se/fk/gron/anknytande-sakfragetyper/bidragssparr", 1, "Bidragsspärr", "bidragssparr" );

    AnknytandeSakfragetyper( String id, int version, String namn, String kod)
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
