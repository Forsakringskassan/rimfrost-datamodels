import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import se.fk.mimer.codec.api.CodecComponents;
import se.fk.mimer.codec.api.DecodedPayload;
import se.fk.mimer.codec.api.EncodeRequest;
import se.fk.mimer.codec.api.MimerCodecFactory;
import se.fk.mimer.datamodel.dto.Dataleverans;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.fixtures.MetadataFixtures;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import testUtils.ObjectMapperProducer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenerateExampleFiles
{
    ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();
    CodecComponents components = MimerCodecFactory.create();

    @Test
    void yrkande_to_json() throws IOException
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        String yrkandeJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString( yrkande );
        storeFile( "YrkandeExempelJSON.json", yrkandeJson );
    }

    @Test
    void yrkande_to_jsonld() throws IOException
    {
        DecodedPayload decoded = generateDecodedPayload();
        String jsonld = new String(
                components.getInspector().extractBaseDataJsonBytes( decoded.getPayloadBytes() ),
                StandardCharsets.UTF_8
        );
        JsonNode node = mapper.readTree(jsonld);
        String pretty = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);

        storeFile( "YrkandeExempelJSONLD.json", pretty );
    }

    @Test
    void yrkande_to_jsonld_with_context() throws IOException
    {
        DecodedPayload decoded = generateDecodedPayload();
        String jsonld = new String(decoded.getPayloadBytes(), StandardCharsets.UTF_8);

        JsonNode node = mapper.readTree( jsonld );
        ((ObjectNode) node).remove("rawData");
        String pretty = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);

        storeFile( "YrkandeExempelJSONLDWithContext.json", pretty );
    }


    private DecodedPayload generateDecodedPayload(){
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();

        EncodeRequest request = EncodeRequest.builder()
                .data( yrkande )
                .rawData( yrkande )
                .metadata( MetadataFixtures.metadataSJP() )
                .build();

        // Encode
        Dataleverans dataleverans = components.getCodec().encode(request);

        // Decode
       return components.getCodec().decodeYrkande( dataleverans );
    }

    private void storeFile(String filename, String data) throws IOException
    {
        Path target = Path.of( "src", "main", "resources", "examplejson", filename );
        Files.createDirectories(target.getParent());
        Files.writeString(target, data);
        assertEquals( Files.readString( target ), data );
    }
}
