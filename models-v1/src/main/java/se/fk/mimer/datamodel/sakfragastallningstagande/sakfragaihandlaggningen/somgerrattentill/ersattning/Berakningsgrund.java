package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Berakningsgrunder;

import java.util.UUID;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Berakningsgrund
{
    private UUID id;
    private int version;
    private Berakningsgrunder berakningsgrunder;


    public Berakningsgrund(UUID id, int version, Berakningsgrunder berakningsgrunder )
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.berakningsgrunder = Objects.requireNonNull(berakningsgrunder,"berakningsgrunder can't be null");
    }


    public String getVarde()
    {
        return berakningsgrunder.getBerakningsgrunder().toString();
    }
}
