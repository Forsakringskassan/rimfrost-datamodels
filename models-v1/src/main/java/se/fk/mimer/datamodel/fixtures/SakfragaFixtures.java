package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.forman.AnknytandeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.BerattigadeSakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;

import java.util.List;
import java.util.UUID;

public class SakfragaFixtures
{
    public SakfragaFixtures()
    {
    }

    public static Sakfragetyp createSakfragetyp()
    {
        return Sakfragetyp.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .beskrivning( "Testsakfråga" )
                .tillhorProdukt( List.of( ProduktFixtures.createForman() ) )
                .berattigadSakfragetyp( BerattigadeSakfragetyper.SJUKPENNING )
                .anknytandeSakfragetyp( AnknytandeSakfragetyper.BIDRAGSSPARR )
                .sakfragetypkategori( Sakfragetypkategorier.DAGERSATTNING )
                .initierasAvIngangar( List.of( IngangFixtures.createIngang()) )
                .build();
    }
}
