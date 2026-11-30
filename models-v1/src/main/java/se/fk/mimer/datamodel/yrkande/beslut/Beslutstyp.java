package se.fk.mimer.datamodel.yrkande.beslut;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Versionsbeslutstyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Beslutstyp implements DataModel
{
    @NonNull
    private UUID id;
    @NonNull
    private Versionsbeslutstyper versionsbesluttyp;

    public Beslutstyp( @NonNull UUID id, @NonNull Versionsbeslutstyper versionsbesluttyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.versionsbesluttyp = Objects.requireNonNull( versionsbesluttyp, "versionsbesluttyp can't be null" );
    }
}
