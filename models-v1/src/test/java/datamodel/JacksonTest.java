package datamodel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.DataModel;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.inkomst.InkomstAvTjanst;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.adress.Folkbokforingsadress;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class JacksonTest {

    private final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .findAndRegisterModules(); // gör JSON läsbart i loggen

    /*** Serialisera ett nytt objekt – ska innehålla "type" ***/
    @Test
    void serialize_InkomstAvTjanst_containsType() throws Exception {
        // --- bygg ett minimalt FysiskPerson‑objekt ---
        FysiskPerson person = new FysiskPerson("123", "Andersson", "Anna", "kvinna", new Folkbokforingsadress("", "adress 1", "adress 2", "1337", "test"));

        // --- skapa InkomstAvTjanst‑instansen ---
        InkomstAvTjanst inkomst = InkomstAvTjanst.builder()
                .id(UUID.randomUUID())
                .version(1)
                .avserFysiskPerson(person)
                .build();

        // --- serialisera ---
        String json = mapper.writeValueAsString(inkomst);
        System.out.println("Serialiserad JSON:\n" + json);

        // --- verifiera att "type" finns och har rätt namn ---
        assertTrue(json.contains("\"type\""));
        assertTrue(json.contains("\"type\" : \"InkomstAvTjanst\""));
    }

    /*** Deserialisera gammal JSON utan "type" – ska hitta rätt klass ***/
    @Test
    void deserialize_OldJson_withoutType_returnsCorrectSubclass() throws Exception {
        // ---- gammal JSON utan type som är av typen InkomstAvTjanst(syns pga den har ett unikt fält "avserAnstallningar" som inte de andra inkomst-typerna har) ----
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
                      "id" : null,
                      "version" : 0,
                      "careOf" : "",
                      "utdelningsadress1" : "adress 1",
                      "utdelningsadress2" : "adress 2",
                      "postnummer" : "1337",
                      "postort" : "test"
                    }
                  },
                  "avserAnstallningar" : null,
                  "avserSpecificeradeErsattningsperioder" : null
                }
                """;

        DataModel model = mapper.readValue(oldJson, Inkomst.class);

        // ---- kontrollera att vi faktiskt fick en InkomstAvTjanst‑instans ----
        assertNotNull(model);
        System.out.println("Serialiserad JSON:\n" + oldJson);
        assertTrue(model instanceof InkomstAvTjanst,
                "Expected instance of InkomstAvTjanst, got " + model.getClass());

        InkomstAvTjanst deserialized = (InkomstAvTjanst) model;
        assertEquals(UUID.fromString("c6e2a3b4-1111-2222-3333-444455556666"),
                deserialized.getId());
    }
}