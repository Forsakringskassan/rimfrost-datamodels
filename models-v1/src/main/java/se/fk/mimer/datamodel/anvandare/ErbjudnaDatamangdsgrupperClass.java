package se.fk.mimer.datamodel.anvandare;

import lombok.NonNull;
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
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private String namn;
    @NonNull
    private String beskrivning;
    @NonNull
    private ErbjudnaDatamangdsgrupperEnum erbjudnaDatamangdsgrupperEnum;

    public ErbjudnaDatamangdsgrupperClass( @NonNull UUID id, int version, @NonNull String namn,
                                           @NonNull String beskrivning,
                                           @NonNull ErbjudnaDatamangdsgrupperEnum erbjudnaDatamangdsgrupperEnum )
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
        this.beskrivning = Objects.requireNonNull( beskrivning, "beskrivning can't be null" );
        if( beskrivning.isBlank() )
        {
            throw new IllegalArgumentException( "beskrivning can't be blank" );
        }
        this.erbjudnaDatamangdsgrupperEnum = Objects.requireNonNull( erbjudnaDatamangdsgrupperEnum,
                "erbjudnaDatamangdsgrupper can't be null" );
    }
}
