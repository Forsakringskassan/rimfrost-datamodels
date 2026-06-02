package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.handlaggning.HandlaggningsIDTyp;
import se.fk.mimer.datamodel.handlaggning.Handlaggningsspecifikation;
import se.fk.mimer.datamodel.referensdata.handlaggning.HandlaggningsIDTyper;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;

import java.time.ZonedDateTime;
import java.util.UUID;

public class HandlaggningFixtures
{
    private HandlaggningFixtures() {}

    public static Handlaggning valid() {
        return valid( FixtureUtil.newId(), FixtureUtil.revision1() );
    }

    public static Handlaggningsspecifikation createHandlaggningsspecifikation()
    {
        return Handlaggningsspecifikation.builder()
                .id( "123321" )
                .bpmnUrl( "http://example.com" )
                .namn( "testSpec" )
                .beskrivning( "test" )
                .build();
    }

    public static HandlaggningsIDTyp createHandlaggningsIDTyp()
    {
        return HandlaggningsIDTyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .beloppstyp( HandlaggningsIDTyper.AST_ARENDE )
                .build();
    }

    public static Handlaggning valid( UUID id, int revision) {
        return Handlaggning.builder()
                .id( id )
                .version( revision )
                .avserHandlaggningsspecifikation( createHandlaggningsspecifikation() )
                .handlaggningsIdTyp( createHandlaggningsIDTyp() )
                .handlaggningsIdVarde( UUID.randomUUID().toString() )
                .skapadTS( ZonedDateTime.now() )
                .build();
    }
}
