package se.fk.mimer.datamodel.anvandare;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangdsgrupperEnum;

import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class ErbjudnaDatamangdsgrupperClass implements DataModel
{
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;
    private ErbjudnaDatamangdsgrupperEnum erbjudnaDatamangdsgrupperEnum;

    public ErbjudnaDatamangdsgrupperClass( UUID id, int version, String namn, String beskrivning,
                                           ErbjudnaDatamangdsgrupperEnum erbjudnaDatamangdsgrupperEnum )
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
        this.erbjudnaDatamangdsgrupperEnum = Objects.requireNonNull( erbjudnaDatamangdsgrupperEnum,
                "erbjudnaDatamangdsgrupper can't be null" );
    }
}
