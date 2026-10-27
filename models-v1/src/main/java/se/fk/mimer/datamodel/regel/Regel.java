package se.fk.mimer.datamodel.regel;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Regel implements DataModel
{
    private UUID id;
    private int version;
    private UUID regelIdFKVERA;
    private String beskrivning;
    private String avslagstext;
    private String referensTillFordjupadRegeltolkning;
    private Collection<Lagrum> lagrum;

    public Regel(UUID id, int version, UUID regelIdFKVERA, String beskrivning, String avslagstext, String referensTillFordjupadRegeltolkning, Collection<Lagrum> lagrum)
    {
       this.id = Objects.requireNonNull(id, "id can't be null");
       this.version = version;
       this.regelIdFKVERA = Objects.requireNonNull(regelIdFKVERA, "regelIdFKVERA can't be null");
       this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
       this.avslagstext = Objects.requireNonNull(avslagstext, "avslagstext can't be null");
       this.referensTillFordjupadRegeltolkning = Objects.requireNonNull(referensTillFordjupadRegeltolkning, "referensTillFordjupadRegeltolkning can't be null");
       this.lagrum = Objects.requireNonNull(lagrum, "lagrum can't be null");
       if(lagrum.isEmpty())
       {
           throw new IllegalArgumentException("lagrum can't be empty");
       }
    }
}
