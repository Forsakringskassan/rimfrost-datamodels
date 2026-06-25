package se.fk.mimer.codec.jsonld;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.fk.mimer.codec.jsonld.builder.NodeTraverser;
import se.fk.mimer.codec.jsonld.field.FieldNameResolver;
import se.fk.mimer.codec.jsonld.field.FieldToClassMapBuilder;
import se.fk.mimer.codec.registry.DefaultTypeRegistry;
import se.fk.mimer.codec.registry.TypeRegistry;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Verifierar att NodeTraverser hanterar fältnamnskollisioner korrekt
 * när två klasser i arvshierarkin delar fältnamn men har olika typer.
 *
 * <p></p>
 *
 * Kollisionen uppstod i den gamla platta Map<String, Class<?>> när
 * ChildA.child och ChildB.child hade samma fältnamn men pekade på
 * olika registrerade klasser — en skrev över den andra.
 */
class FieldCollisionTest
{

    // --- Minimala testklasser som simulerar kollisionen ---

    static class Base
    {
        public String id;
    }

    static class ChildADetail
    {
        public String id;
        public String aSpecific;
    }

    static class ChildBDetail
    {
        public String id;
        public String bSpecific;
    }

    static class ChildCDetail
    {
        public String id;
        public String cSpecific;
    }

    /**
     * Båda subklasserna har ett fält med namnet "child" men olika typer.
     */
    static class ChildA extends Base
    {
        public ChildADetail child; // <-- kollision på fältnamnet "child"
    }

    static class ChildB extends Base
    {
        public ChildBDetail child; // <-- kollision på fältnamnet "child"
    }

    static class ChildC extends Base
    {
        public ChildCDetail child; // <-- kollision på fältnamnet "child"
    }

    // --- Testinfrastruktur ---

    private ObjectMapper mapper;
    private TypeRegistry typeRegistry;
    private NodeTraverser traverser;

    @BeforeEach
    void setUp()
    {
        mapper = new ObjectMapper();

        Map<Class<?>, String> classToToken = Map.of(
                Base.class, "Base",
                ChildA.class, "ChildA",
                ChildB.class, "ChildB",
                ChildC.class, "ChildC",
                ChildADetail.class, "ChildADetail",
                ChildBDetail.class, "ChildBDetail",
                ChildCDetail.class, "ChildCDetail"
        );
        Map<String, Class<?>> tokenToClass = Map.of(
                "Base", Base.class,
                "ChildA", ChildA.class,
                "ChildB", ChildB.class,
                "ChildC", ChildC.class,
                "ChildADetail", ChildADetail.class,
                "ChildBDetail", ChildBDetail.class,
                "ChildCDetail", ChildCDetail.class
        );

        typeRegistry = new DefaultTypeRegistry( "1.0", classToToken, tokenToClass );

        Set<Class<?>> registered = typeRegistry.getRegisteredClasses();
        Map<String, Map<String, Class<?>>> fieldToClass =
                FieldToClassMapBuilder.build( registered );

        traverser = new NodeTraverser(
                new FieldNameResolver(),
                typeRegistry,
                fieldToClass,
                mapper
        );
    }

    @Test
    @DisplayName( "ChildA.child ska resolvas till ChildADetail, inte ChildBDetail" )
    void childA_child_resolves_to_ChildADetail()
    {
        ObjectNode childNode = mapper.createObjectNode();
        childNode.put( "id", "detail-a-uuid" );
        childNode.put( "aSpecific", "värde" );

        ObjectNode sourceNode = mapper.createObjectNode();
        sourceNode.put( "id", "child-a-uuid" );
        sourceNode.set( "child", childNode );

        ObjectNode result = traverser.traverse( sourceNode, ChildA.class );

        ObjectNode traversedChild = (ObjectNode) result.get( "fk:child" );
        String actualType = traversedChild.get( "@type" ).asText();

        assertEquals( "fk:ChildADetail", actualType,
                "child i ChildA ska traverseras som ChildADetail" );
    }

    @Test
    @DisplayName( "ChildB.child ska resolvas till ChildBDetail, inte ChildADetail" )
    void childB_child_resolves_to_ChildBDetail()
    {
        ObjectNode childNode = mapper.createObjectNode();
        childNode.put( "id", "detail-b-uuid" );
        childNode.put( "bSpecific", "värde" );

        ObjectNode sourceNode = mapper.createObjectNode();
        sourceNode.put( "id", "child-b-uuid" );
        sourceNode.set( "child", childNode );

        ObjectNode result = traverser.traverse( sourceNode, ChildB.class );

        ObjectNode traversedChild = (ObjectNode) result.get( "fk:child" );
        String actualType = traversedChild.get( "@type" ).asText();

        assertEquals( "fk:ChildBDetail", actualType,
                "child i ChildB ska traverseras som ChildBDetail" );
    }

    @Test
    @DisplayName( "ChildC.child ska resolvas till ChildCDetail, inte ChildADetail eller ChildBDetail" )
    void childC_child_resolves_to_ChildCDetail()
    {
        ObjectNode childNode = mapper.createObjectNode();
        childNode.put( "id", "detail-c-uuid" );
        childNode.put( "cSpecific", "värde" );

        ObjectNode sourceNode = mapper.createObjectNode();
        sourceNode.put( "id", "child-c-uuid" );
        sourceNode.set( "child", childNode );

        ObjectNode result = traverser.traverse( sourceNode, ChildC.class );

        ObjectNode traversedChild = (ObjectNode) result.get( "fk:child" );
        String actualType = traversedChild.get( "@type" ).asText();

        assertEquals( "fk:ChildCDetail", actualType,
                "child i ChildC ska traverseras som ChildCDetail" );
    }
}