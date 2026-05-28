package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;

import java.util.UUID;

public class ProduktFixtures
{
    private ProduktFixtures() {}

    public static Produkt createForman()
    {
        return Produkt.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .produkttyp( Produkttyper.SJUKPENNING )
                .produktnamn( "Testförmån" )
                .beskrivning( "Testbeskrivning" )
                .tillhorOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                .build();
    }

}
