package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.sakfraga.medanknytningtillformaner.SFBInkomsttyper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class SFBInkomsttyp implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private SFBInkomsttyper SFBInkomstTyp;

    public SFBInkomsttyp( @NonNull UUID id, int version, @NonNull SFBInkomsttyper SFBInkomstTyp )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        if( version < 1 )
        {
            throw new IllegalArgumentException( "version can't be less than 1" );
        }
        this.version = version;
        this.SFBInkomstTyp = Objects.requireNonNull( SFBInkomstTyp, "SFBInkomstTyp can't be null" );
    }
}
