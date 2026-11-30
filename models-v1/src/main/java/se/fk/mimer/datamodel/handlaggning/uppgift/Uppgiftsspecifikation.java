package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private String namn;
    @NonNull
    private String uppgiftsbeskrivning;
    @NonNull
    private Verksamhetslogiktyper verksamhetslogiktyp;
    @NonNull
    private Behorighetsroll behorighetsroll;
    @NonNull
    private String applikationsId;
    @NonNull
    private String guiURL;
    @NonNull
    private Collection<Regel> avserRegler;

    public Uppgiftsspecifikation( @NonNull UUID id, int version, @NonNull String namn,
                                  @NonNull String uppgiftsbeskrivning,
                                  @NonNull Verksamhetslogiktyper verksamhetslogiktyp,
                                  @NonNull Behorighetsroll behorighetsroll, @NonNull String applikationsId,
                                  @NonNull String guiURL, @NonNull Collection<Regel> avserRegler )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.namn = Objects.requireNonNull( namn, "namn can't be null" );
        if( namn.isBlank() )
        {
            throw new IllegalArgumentException( "namn can't be blank" );
        }
        this.uppgiftsbeskrivning = Objects.requireNonNull( uppgiftsbeskrivning, "uppgiftsbeskrivning can't be null" );
        if( uppgiftsbeskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "uppgiftsbeskrivning can't be blank" );
        }
        this.verksamhetslogiktyp = Objects.requireNonNull( verksamhetslogiktyp, "verksamhetslogiktyp can't be null" );
        this.behorighetsroll = Objects.requireNonNull( behorighetsroll, "behorighetsroll can't be null" );
        this.applikationsId = Objects.requireNonNull( applikationsId, "applikationsId can't be null" );
        if( applikationsId.isBlank() )
        {
            throw new IllegalArgumentException( "applikationsId can't be blank" );
        }
        this.guiURL = Objects.requireNonNull( guiURL, "guiURL can't be null" );
        if( guiURL.isBlank() )
        {
            throw new IllegalArgumentException( "guiURL can't be blank" );
        }
        this.avserRegler = Objects.requireNonNull( avserRegler, "avserRegler can't be null" );
    }
}
