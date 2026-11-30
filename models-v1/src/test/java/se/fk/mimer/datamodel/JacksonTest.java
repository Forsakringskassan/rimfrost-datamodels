package se.fk.mimer.datamodel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.inkomst.InkomstAvTjanst;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.adress.Folkbokforingsadress;
import se.fk.mimer.datamodel.referensdata.anvandare.Yrkesroller;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class JacksonTest
{

    private final ObjectMapper mapper = new ObjectMapper()
            .enable( SerializationFeature.INDENT_OUTPUT )
            .findAndRegisterModules(); // gör JSON läsbart i loggen

    /*** Serialisera ett nytt objekt – ska innehålla "type" ***/
    @Test
    void serialize_InkomstAvTjanst_containsType() throws Exception
    {
        // --- bygg ett minimalt FysiskPerson‑objekt ---
        FysiskPerson person = new FysiskPerson( "123", "Andersson", "Anna", "kvinna",
                new Folkbokforingsadress( UUID.randomUUID(), 1, "",
                "adress 1", "adress 2", "1337", "test" ) );


        // --- bygg en minimal Anställning-objekt för inkomsten ---
        Anstallning anstallning = Anstallning.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .anstallninggradProcent( 100 )
                .forstaAnstallningsdag( ZonedDateTime.now() )
                .sistaAnstallningsdag( null )
                .harAvtalMedOrganisation( Organisationer.FORSAKRINGSKASSAN )
                .avserFysiskPerson( person )
                .avserRoll( Yrkesroll.builder()
                        .id( UUID.randomUUID() )
                        .version( 1 )
                        .yrkesroll( Yrkesroller.SYSTEMUTVECKLARE )
                        .build()
                ).build();

        // --- skapa InkomstAvTjanst‑instansen ---
        InkomstAvTjanst inkomst = InkomstAvTjanst.builder()
                .id( UUID.randomUUID() )
                .version( 1 )
                .avserFysiskPerson( person )
                .avserAnstallningar( anstallning )
                .avserSpecificeradeErsattningsperioder( List.of() )
                .build();

        // --- serialisera ---
        String json = mapper.writeValueAsString( inkomst );
        System.out.println( "Serialiserad JSON:\n" + json );

        // --- verifiera att "type" finns och har rätt namn ---
        assertTrue( json.contains( "\"type\"" ) );
        assertTrue( json.contains( "\"type\" : \"InkomstAvTjanst\"" ) );
    }

    /*** Deserialisera gammal JSON utan "type" – ska hitta rätt klass ***/
    @Test
    void deserialize_OldJson_withoutType_returnsCorrectSubclass() throws Exception
    {
        // ---- gammal JSON utan type som är av typen InkomstAvTjanst(syns pga den har ett unikt fält
        // "avserAnstallningar" som inte de andra inkomst-typerna har) ----
        String oldJson = """
                        {
                          "id" : "c6e2a3b4-1111-2222-3333-444455556666",
                          "version" : 1,
                          "avserFysiskPerson" : {
                            "id" : "123",
                            "efternamn" : "Andersson",
                            "fornamn" : "Anna",
                            "kon" : "kvinna",
                            "adress" : {
                              "id" : "04430110-de3d-4bdf-be2b-46b16cdd45c9",
                              "version" : 1,
                              "careOf" : "",
                              "utdelningsadress1" : "adress 1",
                              "utdelningsadress2" : "adress 2",
                              "postnummer" : "1337",
                              "postort" : "test"
                            }
                          },
                          "avserAnstallningar" : {
                            "id" : "cc7b5dfd-990a-4972-aaac-a28d0461d9ab",
                            "version" : 1,
                            "anstallninggradProcent" : 100,
                            "forstaAnstallningsdag" : 1795697178.574066278,
                            "sistaAnstallningsdag" : null,
                            "harAvtalMedOrganisation" : {
                              "kod" : "forsakringskassan",
                              "id" : "https://data.sfa.se/fk/bolagsverket/forsakringskassan",
                              "version" : 1,
                              "organisationsFormkod" : {
                                "kod" : "fk",
                                "id" : "https://data.sfa.se/fk/bolagsverket/organisations-formkoder/fk",
                                "version" : 1,
                                "namn" : "Försäkringskassan"
                              },
                              "juridiskFormkodKod" : {
                                "kod" : "statliga-myndigheter-81",
                                "id" : "https://data.sfa.se/fk/bolagsverket/juridiska-formkoder/statliga-myndigheter-81",
                                "version" : 1,
                                "namn" : "Statliga myndigheter"
                              },
                              "organisationsIdentitetsKod" : {
                                "kod" : "organisationsnummer",
                                "id" : "https://data.sfa.se/fk/bolagsverket/organisationsidentitetskoder/organisationsnummer",
                                "version" : 1,
                                "namn" : "Organisationsnummer"
                              }
                            },
                            "avserFysiskPerson" : {
                              "id" : "123",
                              "efternamn" : "Andersson",
                              "fornamn" : "Anna",
                              "kon" : "kvinna",
                              "adress" : {
                                "id" : "04430110-de3d-4bdf-be2b-46b16cdd45c9",
                                "version" : 1,
                                "careOf" : "",
                                "utdelningsadress1" : "adress 1",
                                "utdelningsadress2" : "adress 2",
                                "postnummer" : "1337",
                                "postort" : "test"
                              }
                            },
                            "avserRoll" : {
                              "id" : "6bbd1e97-0b07-4d57-9f52-458dc7fdd80f",
                              "version" : 1,
                              "yrkesroll" : "SYSTEMUTVECKLARE"
                            }
                          },
                          "avserSpecificeradeErsattningsperioder" : [ ]
                        }
                """;

        DataModel model = mapper.readValue( oldJson, Inkomst.class );

        // ---- kontrollera att vi faktiskt fick en InkomstAvTjanst‑instans ----
        assertNotNull( model );
        System.out.println( "Serialiserad JSON:\n" + oldJson );
        assertTrue( model instanceof InkomstAvTjanst,
                "Expected instance of InkomstAvTjanst, got " + model.getClass() );

        InkomstAvTjanst deserialized = (InkomstAvTjanst) model;
        assertEquals( UUID.fromString( "c6e2a3b4-1111-2222-3333-444455556666" ),
                deserialized.getId() );
    }
}