package se.fk.mimer.datamodel.anvandare;

import lombok.NonNull;
import se.fk.mimer.datamodel.DataModel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangderEnum;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class ErbjudnaDatamangderClass implements DataModel
{
    @NonNull
    private UUID id;
    private int version;
    @NonNull
    private String namn;
    @NonNull
    private String beskrivning;
    @NonNull
    private ErbjudnaDatamangderEnum erbjudnaDatamangderEnum;
    private ErbjudnaDatamangdsgrupperClass tillhorErbjudanDatamangdsgrupp;

    public Optional<ErbjudnaDatamangdsgrupperClass> getTillhorErbjudanDatamangdsgrupp()
    {
        return Optional.ofNullable( tillhorErbjudanDatamangdsgrupp );
    }

    public ErbjudnaDatamangderClass
            ( @NonNull UUID id, int version, @NonNull String namn, @NonNull String beskrivning,
              @NonNull ErbjudnaDatamangderEnum erbjudnaDatamangderEnum,
              ErbjudnaDatamangdsgrupperClass tillhorErbjudanDatamangdsgrupp )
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
        this.erbjudnaDatamangderEnum = Objects.requireNonNull( erbjudnaDatamangderEnum, "erbjudnaDatamangder can't be" +
                " null" );
        this.tillhorErbjudanDatamangdsgrupp = tillhorErbjudanDatamangdsgrupp;
    }
}
