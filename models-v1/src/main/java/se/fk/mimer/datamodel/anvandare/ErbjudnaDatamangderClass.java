package se.fk.mimer.datamodel.anvandare;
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
    private UUID id;
    private int version;
    private String namn;
    private String beskrivning;
    private ErbjudnaDatamangderEnum erbjudnaDatamangderEnum;
    private ErbjudnaDatamangdsgrupperClass tillhorErbjudanDatamangdsgrupp;

    public Optional<ErbjudnaDatamangdsgrupperClass> getTillhorErbjudanDatamangdsgrupp()
    {
        return Optional.ofNullable( tillhorErbjudanDatamangdsgrupp );
    }

    public ErbjudnaDatamangderClass
            ( UUID id, int version, String namn, String beskrivning,
              ErbjudnaDatamangderEnum erbjudnaDatamangderEnum,
              ErbjudnaDatamangdsgrupperClass tillhorErbjudanDatamangdsgrupp )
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
        this.erbjudnaDatamangderEnum = Objects.requireNonNull( erbjudnaDatamangderEnum, "erbjudnaDatamangder can't be null" );
        this.tillhorErbjudanDatamangdsgrupp = tillhorErbjudanDatamangdsgrupp;
    }
}
