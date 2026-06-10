package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;

public class ProduktFixtures
{
    private ProduktFixtures() {}

    public static Produkt PRODUKT;

    public static Produkt createProdukt()
    {
        if( PRODUKT == null )
        {
            PRODUKT = Produkt.builder()
                    .id( CompleteFixtureIDValues.PRODUKT_ID )
                    .version( 1 )
                    .produkttyp( Produkttyper.SJUKPENNING )
                    .produktnamn( "Testförmån" )
                    .beskrivning( "Testbeskrivning" )
                    .tillhorOrganisationsenhet( OrganisationsFixtures.createOrganisationsenhet() )
                    .build();
        }
        return PRODUKT;
    }

}
