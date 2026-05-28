package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Berakningsgrunder;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Berakningsgrund
{
    @NotNull
    private UUID id;
    @NotNull
    @Min(1)
    private int version;
    @NotNull
    private Berakningsgrunder berakningsgrunder;

    public String getVarde()
    {
        return berakningsgrunder.getBerakningsgrunder().toString();
    }
}
