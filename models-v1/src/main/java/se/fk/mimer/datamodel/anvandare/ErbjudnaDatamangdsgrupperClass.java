package se.fk.mimer.datamodel.anvandare;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangdsgrupper;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class ErbjudnaDatamangdsgrupperClass
{
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;
    private ErbjudnaDatamangdsgrupper erbjudnaDatamangdsgrupper;

    public ErbjudnaDatamangdsgrupperClass( UUID id, int version, String namn, String beskrivning,
                                           ErbjudnaDatamangdsgrupper erbjudnaDatamangdsgrupper )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.version = version;
        this.namn = Objects.requireNonNull( namn, "namn can't be null" );
        if( namn.isBlank() )
        {
            throw new IllegalArgumentException( "namn can't be blank" );
        }
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
        if( beskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "beskrivning can't be blank" );
        }
        this.erbjudnaDatamangdsgrupper = Objects.requireNonNull( erbjudnaDatamangdsgrupper,
                "erbjudnaDatamangdsgrupper can't be null" );
    }
}
