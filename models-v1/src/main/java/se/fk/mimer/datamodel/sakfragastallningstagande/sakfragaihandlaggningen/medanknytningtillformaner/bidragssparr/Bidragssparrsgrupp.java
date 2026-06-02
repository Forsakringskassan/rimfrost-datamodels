package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Bidragssparrsgrupp
{
    private UUID id;
    private int version;
    private String bspnamn;
    private String beskrivning;
    private Organisationsenhet tillhorOrganisationsenhet;
    private List<Sakfragetyp> avserSakfragetyperna;
    private Bsptyper bspgrupp;

    public Bidragssparrsgrupp(UUID id, int version, String bspnamn, String beskrivning, Organisationsenhet tillhorOrganisationsenhet, List<Sakfragetyp> avserSakfragetyperna, Bsptyper bspgrupp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.bspnamn = Objects.requireNonNull(bspnamn, "bspnamn can't be null");
        if(bspnamn.isBlank())
        {
            throw new IllegalArgumentException("bspnamn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        this.tillhorOrganisationsenhet = Objects.requireNonNull(tillhorOrganisationsenhet, "tillhorOrganisationsenhet can't be null");
        this.avserSakfragetyperna = Objects.requireNonNull(avserSakfragetyperna, "avserSakfragetyperna can't be null");
        if(avserSakfragetyperna.isEmpty())
        {
            throw new IllegalArgumentException("avserSakfragetyperna can't be empty");
        }
        this.bspgrupp = Objects.requireNonNull(bspgrupp, "bspgrupp can't be null");
    }
}
