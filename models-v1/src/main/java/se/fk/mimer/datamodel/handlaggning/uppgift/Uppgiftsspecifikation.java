package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Verksamhetslogiktyper;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroll;
import se.fk.mimer.datamodel.regel.Regel;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Uppgiftsspecifikation implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private String uppgiftsbeskrivning;
    private Verksamhetslogiktyper verksamhetslogiktyp;
    private Behorighetsroll behorighetsroll;
    private String applikationsId;
    private String guiURL;
    private Collection<Regel> avserRegler;

    public Uppgiftsspecifikation(UUID id, int version, String namn, String uppgiftsbeskrivning, Verksamhetslogiktyper verksamhetslogiktyp, Behorighetsroll behorighetsroll, String applikationsId, String guiURL, Collection<Regel> avserRegler)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.version = version;
       if(version < 1)
       {
           throw new IllegalArgumentException("version can't be less than 1");
       }
       this.namn = Objects.requireNonNull(namn, "namn can't be null");
       if(namn.isBlank())
       {
           throw new IllegalArgumentException("namn can't be blank");
       }
       this.uppgiftsbeskrivning = Objects.requireNonNull(uppgiftsbeskrivning, "uppgiftsbeskrivning can't be null");
       if(uppgiftsbeskrivning.isBlank())
       {
           throw new IllegalArgumentException("uppgiftsbeskrivning can't be blank");
       }
       this.verksamhetslogiktyp = Objects.requireNonNull(verksamhetslogiktyp, "verksamhetslogiktyp can't be null");
       this.behorighetsroll = Objects.requireNonNull(behorighetsroll, "behorighetsroll can't be null");
       this.applikationsId = Objects.requireNonNull(applikationsId, "applikationsId can't be null");
       if(applikationsId.isBlank())
       {
           throw new IllegalArgumentException("applikationsId can't be blank");
       }
       this.guiURL = Objects.requireNonNull(guiURL, "guiURL can't be null");
       if(guiURL.isBlank())
       {
           throw new IllegalArgumentException("guiURL can't be blank");
       }
       this.avserRegler = avserRegler;
    }

    public Optional<Collection<Regel>> getAvserRegler()
    {
        return Optional.ofNullable( avserRegler );
    }
}
