package se.fk.mimer.producermodels.models;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.uuid.Generators;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import se.fk.mimer.producermodels.DataObject;
import se.fk.mimer.producermodels.Kontouppgift;
import se.fk.mimer.producermodels.Period;
import se.fk.mimer.producermodels.Utforare;
import se.fk.mimer.producermodels.utils.ObjectMapperProducer;
import se.fk.mimer.producermodels.utils.TestdataUtil;
import se.fk.rdl.utils.errorhandling.exceptions.MimerException;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static se.fk.mimer.producermodels.utils.TestCDIUtility.inject;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UtforareTest
{
    Validator validator = inject(Validator.class);

    ObjectMapper mapper = new ObjectMapperProducer().getObjectMapper();

    @ParameterizedTest()
    @Tag("UtforareValidationTest")
    @MethodSource("provideUtforareTestData")
    void UtforareIsValid(Utforare utforareImpl, int expectedResult) {
        Set<ConstraintViolation<Utforare>> violations = validator.validate(utforareImpl);
        System.out.println(violations.size());
        assertEquals( expectedResult, violations.size() );
    }

    @Test
    @Tag( "UtforareSerializationTest" )
    void UtforareIsSerializable() throws JsonProcessingException
    {
        String data = TestdataUtil.readResourceFile( "dataobjects/utforare.json" );
        DataObject dataObject = mapper.readValue( data, Utforare.class );
        assertInstanceOf( Utforare.class, dataObject );
        Utforare utforare = (Utforare) dataObject;
        assertEquals( 1, utforare.getKategori() );
    }


    @Test
    void historicalUtforareWithoutKategoriGetsZero() throws JsonProcessingException
    {
        String data = """
            {
              "@type": "Utforare",
              "avserPerson": "194201014242",
              "faststallsForKundbehov": "0197f8b5-12c4-7e9f-a3d0-4f5628b7d2c3",
              "id": "01a2c395-ff3e-7d12-8ab9-7e5dc1f47e90",
              "version": 1
            }
            """;

        Utforare utforare = mapper.readValue( data, Utforare.class );

        assertEquals( 0, utforare.getKategori() );
    }

    @Test
    void utforareWithKategoriIsDeserialized() throws JsonProcessingException
    {
        String data = """
            {
              "@type": "Utforare",
              "avserPerson": "194201014242",
              "faststallsForKundbehov": "0197f8b5-12c4-7e9f-a3d0-4f5628b7d2c3",
              "id": "01a2c395-ff3e-7d12-8ab9-7e5dc1f47e90",
              "version": 1,
              "kategori": 3
            }
            """;

        Utforare utforare = mapper.readValue( data, Utforare.class );

        assertEquals( 3, utforare.getKategori() );
    }

    @Test
    void utforareIsSerializedWithKategori() throws JsonProcessingException
    {
        Utforare utforare = new Utforare(
                UUID.randomUUID(),
                UUID.randomUUID(),
                1,
                "avserPerson",
                null,
                null,
                null,
                null,
                null,
                3
        );

        String json = mapper.writeValueAsString( utforare );

        assertTrue( json.contains( "\"kategori\":3" ) );
        assertFalse( json.contains( "\"punkt\"" ) );
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 2, 3, 4 })
    void validKategoriIsAccepted(int kategori)
    {
        assertDoesNotThrow(() ->
                new Utforare(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        1,
                        "avserPerson",
                        null,
                        null,
                        null,
                        null,
                        null,
                        kategori
                )
        );
    }

    @ParameterizedTest
    @ValueSource(ints = { -1, 5 })
    void invalidKategoriThrowsException(int kategori)
    {
        assertThrows(
                MimerException.class,
                () -> new Utforare(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        1,
                        "avserPerson",
                        null,
                        null,
                        null,
                        null,
                        null,
                        kategori
                )
        );
    }

    private static Stream<Arguments> provideUtforareTestData() {
        UUID uuid = Generators.timeBasedEpochRandomGenerator().generate();
        ZonedDateTime date = ZonedDateTime.of(1900, 1, 1, 0, 0, 0, 0, ZoneId.systemDefault());
        Kontouppgift validKontoUtforare = new Kontouppgift("typ789", "nr0123", Boolean.TRUE);
        Kontouppgift validKontoBetaltjanst = new Kontouppgift( "typ789", "nr0123", Boolean.TRUE);

        return Stream.of(
                Arguments.of(new Utforare(null, null, 0, null, null, null, null, null, null, 1), 3),
                Arguments.of(new Utforare(uuid, null, 0, null, null, null, null, null, null, 1), 2),
                Arguments.of(new Utforare(uuid, uuid, 0, null, null, null, null, null, null, 1), 1),
                Arguments.of(new Utforare(uuid, uuid, 0, null, null, null, null, null, null, 1), 1),
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", null, null, null, null, null, 1), 0),
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", new Period( date, date.plusDays( 5 ) ), "typ", "status", null, null, 1), 0),
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", new Period( date, date.plusDays( 5 ) ), "typ", "status", List.of(validKontoUtforare), List.of(validKontoBetaltjanst), 1 ), 0),
                // Valid with kontoUtforare
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", new Period( date, date.plusDays( 5 ) ), "typ", "status", List.of(validKontoUtforare), null, 1), 0),
                // Valid with kontoBetaltjanst but No konroUtforare
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", new Period( date, date.plusDays( 5 ) ), "typ", "status", null, List.of(validKontoBetaltjanst), 1), 0),
                Arguments.of(new Utforare(uuid, uuid, 0, "avserPerson", new Period( date, date.plusDays( 5 ) ), "typ", "status", Collections.emptyList(), Collections.emptyList(), 1 ), 0)
        );
    }
}