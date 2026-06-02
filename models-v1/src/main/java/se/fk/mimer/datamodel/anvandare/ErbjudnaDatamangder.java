package se.fk.mimer.datamodel.anvandare;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Optional;
import java.util.UUID;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class ErbjudnaDatamangder
{
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;
    private se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangder erbjudnaDatamangder;
    private ErbjudanDatamangdsgrupper tillhorErbjudanDatamangdsgrupp;

    public Optional<ErbjudanDatamangdsgrupper> getTillhorErbjudanDatamangdsgrupp()
    {
        return Optional.ofNullable( tillhorErbjudanDatamangdsgrupp );
    }
    public  ErbjudnaDatamangder
            (UUID id, int version, String namn, String beskrivning,
             se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangder erbjudnaDatamangder,
             ErbjudanDatamangdsgrupper tillhorErbjudanDatamangdsgrupp)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        this.version = version;
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        if(beskrivning.isBlank())
        {
            throw new IllegalArgumentException("beskrivning can't be blank");
        }
        this.erbjudnaDatamangder = Objects.requireNonNull(erbjudnaDatamangder, "erbjudnaDatamangder can't be null");
        this.tillhorErbjudanDatamangdsgrupp = tillhorErbjudanDatamangdsgrupp;
    }
}
