# Codec v1 - Serialisering och Deserialisering

Denna modul innehåller **codec** för serialisering och deserialisering av Mimer-datamodeller version 1. Codec-v1 hanterar omvandling mellan Java-objekt och JSON-LD-format, vilket är det transportformat som används för dataleveranser till och från Mimer.

## 📚 Översikt

### Syfte

Codec-v1 ansvarar för:

- **Serialisering**: Omvandling av Java-objekt till JSON-LD
- **Deserialisering**: Omvandling av JSON-LD till Java-objekt
- **Polymorfism**: Hantering av polymorfa typer via `variant`
- **Konstruktion av payload**: Skapande av korrekt JSON-LD-struktur
- **Encoding/decoding**: Hantering av payload-encoding
- **Validering**: Kontroll av dataleveranser mot kontrakt

### Arkitektur

Codec-v1 är designad för att:

- **Separera transportformat från domänmodeller**: Transportformatet (JSON-LD) kan utvecklas utan att ändra domänmodellerna
- **Stödja parallella schemafamiljer**: Kan hantera både v1 och framtida versioner parallellt
- **Möjliggöra replay**: Historisk data kan alltid deserialiseras mellan aktuell version och aktuell version -1 
- **Erbjuda validering**: Validerar både payload och transportwrapper

## 🔧 Core Komponenter

### 1. **TypeRegistry**

Registrerar alla klasser som kan serialiseras/deserialiseras:

```java
public interface TypeRegistry {
    String getTypeId(Class<?> clazz);
    Class<?> getClazz(String typeId);
    boolean contains(String typeId);
}
```

### 2. **VariantRegistry**

Hanterar polymorfa typer genom att mappa variantnamn till klasser:

```java
public interface VariantRegistry {
    String getVariantName(Class<?> clazz);
    Class<?> getClazz(String variantName);
    boolean contains(String variantName);
}
```

### 3. **Codec**

Huvudgränssnitt för serialisering och deserialisering:

```java
public interface Codec {
    String serialize(Object object);
    <T> T deserialize(String jsonLd, Class<T> targetClass);
    Dataleverans wrap(Object payload, String producentId, String korrelationsId);
    <T> T unwrap(Dataleverans dataleverans, Class<T> targetClass);
}
```

### 4. **ContractValidator**

Validerar att payload och transportwrapper uppfyller kontrakt:

```java
public interface ContractValidator {
    void validate(Dataleverans dataleverans);
    void validatePayload(String jsonLd);
}
```

## 📦 JSON-LD Format

### Payload-struktur

En dataleverans följer JSON-LD `@graph`-format:

```json
{
  "@context": {
    "@vocab": "http://data.fk.se/vocab/",
    "meta": "http://data.fk.se/meta/",
    "common": "http://data.fk.se/common/",
    "fk": "http://data.fk.se/fk/"
  },
  "@graph": [
    {
      "@id": "meta:<uuid>",
      "@type": "fk:Yrkande",
      "meta:typeId": "urn:fk:typ:Yrkande:1.0",
      "meta:version": 1,
      "common:from": "2025-04-22T14:26:00+02:00",
      "common:tom": "2025-04-23T14:26:00+02:00"
    }
  ],
  "rawData": {}
}
```

### Prefix

| Prefix  | Ansvar | Exempel |
|---------|---------|---------|
| `meta:` | Teknisk metadata om noden | `meta:version`, `meta:typeId` |
| `common:` | Generiska återanvändbara datatyper | `common:from`, `common:tom` |
| `fk:` | Verksamhetsdata - domänspecifika fält och typer | `fk:Yrkande`, `fk:FysiskPerson` |

### Graf-noder

- **Objekt med `@id`**: Registrerade i `TypeRegistry`, får JSON-LD-nyckelord
  - `@id` → `meta:<uuid>`
  - `@type` → `fk:KlassNamn`
  - `meta:typeId` → `urn:fk:typ:KlassNamn:schemafamilj`

- **Värde-objekt utan `@id`**: Prefix-mappas men får inga JSON-LD-nyckelord

### rawData

`rawData` innehåller producentens originaldata orörd - inga prefix, inga JSON-LD-nyckelord. Detta gör att:

- Producenten kan skicka ytterligare fält som inte ingår i basmodellen
- Originaldata bevaras för framtida referens
- Systemet kan hantera utökningar utan att ändra kontrakt

## 🔄 Serialisering

### Grundläggande serialisering

```java
// Skapa codec
Codec codec = CodecFactory.createCodec();

// Skapa ett objekt
Yrkande yrkande = new Yrkande();
yrkande.setYrkandeId(UUID.randomUUID());
yrkande.setAvsikt(Avsiktstyp.FORSTA_GANG);

// Serialisera till JSON-LD
String jsonLd = codec.serialize(yrkande);
```

### Serialisering med transportwrapper

```java
// Skapa codec
Codec codec = CodecFactory.createCodec();

// Skapa payload
Yrkande yrkande = new Yrkande();
// ... konfiguration ...

// Wrapa med transportmetadata
Dataleverans dataleverans = codec.wrap(
    yrkande,
    "SJP",  // producentId
    "xyz-123"  // korrelationsId
);

// Serialisera hela dataleveransen
String json = codec.serialize(dataleverans);
```

### Hantering av polymorfism

Codec hanterar automatiskt polymorfa typer genom att använda `variant`:

```java
// Basklass
Inkomst inkomst = new InkomstAvTjanst();
// ... konfiguration ...

// Serialisering lägger till variantinformation
String jsonLd = codec.serialize(inkomst);
// Resultat innehåller variantinformation för deserialisering
```

## 🔍 Deserialisering

### Grundläggande deserialisering

```java
// Skapa codec
Codec codec = CodecFactory.createCodec();

// Deserialisera från JSON-LD
String jsonLd = "...";
Yrkande yrkande = codec.deserialize(jsonLd, Yrkande.class);
```

### Deserialisering med transportwrapper

```java
// Skapa codec
Codec codec = CodecFactory.createCodec();

// Deserialisera hela dataleveransen
String json = "...";
Dataleverans dataleverans = codec.deserialize(json, Dataleverans.class);

// Unwrapa för att få payload
Yrkande yrkande = codec.unwrap(dataleverans, Yrkande.class);
```

### Polymorf deserialisering

Codec identifierar automatiskt vilken subklass som ska skapas baserat på `variant`:

```java
// JSON-LD med variantinformation
String jsonLd = "...";

// Deserialisering skapar rätt subklass
Inkomst inkomst = codec.deserialize(jsonLd, Inkomst.class);
// Resultat är InkomstAvTjanst, InkomstAvNaringsverksamhet, etc.
```

## 📋 Validering

### Validera dataleverans

```java
// Skapa codec
Codec codec = CodecFactory.createCodec();

// Validera dataleverans
Dataleverans dataleverans = ...;
try {
    codec.validate(dataleverans);
    System.out.println("Validering lyckades");
} catch (ContractValidationException e) {
    System.err.println("Validering misslyckades: " + e.getMessage());
}
```

### Validera payload

```java
// Validera JSON-LD payload
String jsonLd = "...";
try {
    codec.validatePayload(jsonLd);
    System.out.println("Payload validerad");
} catch (ContractValidationException e) {
    System.err.println("Payload validering misslyckades: " + e.getMessage());
}
```

### Valideringsfel

Codec kastar `ContractValidationException` vid valideringsfel med:

- Detaljerad felmeddelande
- Felkod för automatisk hantering
- Referens till vilken del av kontraktet som bröts

## 🔄 Replay och versionshantering

### Hantera historisk data

Codec kan deserialisera historisk data oavsett aktuell version:

```java
// Deserialisera gammal data (version 1.0)
String oldJsonLd = "... meta:typeId: urn:fk:typ:Yrkande:1.0 ...";
Yrkande oldYrkande = codec.deserialize(oldJsonLd, Yrkande.class);

// Deserialisera ny data (version 2.0)
String newJsonLd = "... meta:typeId: urn:fk:typ:Yrkande:2.0 ...";
Yrkande newYrkande = codec.deserialize(newJsonLd, Yrkande.class);
```

### Schemafamilj-separering

Codec använder `meta:typeId` för att identifiera schemafamilj och välja rätt deserialiseringslogik:

```java
// Exempel på hur codec hanterar olika schemafamiljer
String typeId = "urn:fk:typ:Yrkande:1.0";
String schemaVersion = TypeRegistry.extractSchemaVersion(typeId);  // "1.0"

// Väljer rätt deserialiseringsstrategi baserat på version
Object result = codec.deserialize(jsonLd, Yrkande.class);
```

## 🛠️ Konfiguration

### Standardkonfiguration

```java
// Skapa codec med standardinställningar
Codec codec = CodecFactory.createCodec();
```

### Anpassad konfiguration

```java
// Skapa codec med anpassade inställningar
Codec codec = CodecFactory.createCodec(CodecConfig.builder()
    .withPrettyPrint(true)  // Formatterad JSON
    .withValidation(true)    // Validering vid serialisering
    .withContextProvider(new CustomContextProvider())
    .build());
```

### Konfigurationsalternativ

| Alternativ | Beskrivning | Standardvärde |
|------------|-------------|---------------|
| `prettyPrint` | Formatterar JSON för läsbarhet | `false` |
| `validation` | Validerar vid serialisering | `true` |
| `contextProvider` | Leverantör av JSON-LD `@context` | `DefaultContextProvider` |
| `dateFormat` | Datumformat för serialisering | ISO-8601 |

## 📝 Användningsexempel

### Exempel 1: Skicka en dataleverans

```java
public class DataleveransSkickare {
    private final Codec codec;
    private final DataleveransTransport transport;
    
    public DataleveransSkickare() {
        this.codec = CodecFactory.createCodec();
        this.transport = new DataleveransTransport();
    }
    
    public void skickaYrkande(Yrkande yrkande, String producentId, String korrelationsId) {
        // Wrapa objektet med transportmetadata
        Dataleverans dataleverans = codec.wrap(yrkande, producentId, korrelationsId);
        
        // Validera innan skickning
        codec.validate(dataleverans);
        
        // Serialisera till JSON
        String json = codec.serialize(dataleverans);
        
        // Skicka via transportlager
        transport.send(json);
    }
}
```

### Exempel 2: Ta emot och bearbeta en dataleverans

```java
public class DataleveransMottagare {
    private final Codec codec;
    private final DataleveransTransport transport;
    
    public DataleveransMottagare() {
        this.codec = CodecFactory.createCodec();
        this.transport = new DataleveransTransport();
    }
    
    public void bearbetaInkommandeDataleverans() {
        // Ta emot dataleverans
        String json = transport.receive();
        
        // Deserialisera transportwrapper
        Dataleverans dataleverans = codec.deserialize(json, Dataleverans.class);
        
        // Validera inkommande data
        codec.validate(dataleverans);
        
        // Unwrapa för att få payload
        Yrkande yrkande = codec.unwrap(dataleverans, Yrkande.class);
        
        // Bearbeta yrkande
        processYrkande(yrkande);
    }
    
    private void processYrkande(Yrkande yrkande) {
        // Bearbetningslogik
    }
}
```

### Exempel 3: Hantera polymorfa typer

```java
public class InkomstProcessor {
    private final Codec codec;
    
    public InkomstProcessor() {
        this.codec = CodecFactory.createCodec();
    }
    
    public void processInkomst(String jsonLd) {
        // Deserialisera polymorf objekt
        Inkomst inkomst = codec.deserialize(jsonLd, Inkomst.class);
        
        // Hantera olika inkomsttyper
        if (inkomst instanceof InkomstAvTjanst) {
            processAnstallningsinkomst((InkomstAvTjanst) inkomst);
        } else if (inkomst instanceof InkomstAvNaringsverksamhet) {
            processNaringsinkomst((InkomstAvNaringsverksamhet) inkomst);
        } else if (inkomst instanceof InkomstAvKapital) {
            processKapitalinkomst((InkomstAvKapital) inkomst);
        }
    }
    
    private void processAnstallningsinkomst(InkomstAvTjanst inkomst) {
        // Specifik logik för anställningsinkomst
    }
    
    private void processNaringsinkomst(InkomstAvNaringsverksamhet inkomst) {
        // Specifik logik för näringsinkomst
    }
    
    private void processKapitalinkomst(InkomstAvKapital inkomst) {
        // Specifik logik för kapitalinkomst
    }
}
```

## 🧪 Testning

### Teststruktur

Tester är organiserade efter funktion:

- `se.fk.mimer.codec.jackson` - Jackson-serialiserings tester
- `se.fk.mimer.codec.jsonld` - JSON-LD-specifika tester
- `se.fk.mimer.codec.registry` - Registry-tester
- `se.fk.mimer.codec.integration` - Integrationstester

### Körning av tester

```bash
# Kör alla tester
gradle :codec-v1:test

# Kör specifik testklass
gradle :codec-v1:test --tests "se.fk.mimer.codec.jackson.DataleveransJacksonTest"

# Generera testtäckningsrapport
gradle :codec-v1:jacocoTestReport
```

### Testdata

Testdata lagras i:
- `src/test/resources/dataobjects/` - JSON-LD testfiler
- Testfixtures från `test-fixtures-v1` modul

## 📦 Beroenden

### Kompilationsberoenden

- **Jackson**: JSON-processering och serialisering
- **Java UUID generator**: Generering av UUID
- **Lombok**: Kodgenerering (getters, setters, etc.)
- **Hibernate Validator**: Valideringslogik
- **Jakarta API**: Jakarta EE-gränssnitt

### Testberoenden

- **JUnit 5**: Testramverk
- **Mockito**: Mockning för tester
- **AssertJ**: Fluent assertions
- **Glassfish Jakarta API**: Jakarta EE-implementation

## 🔄 Migration från legacy-codec

### Skillnader mellan legacy och v1

| Aspekt | Legacy | v1 |
|---------|--------|----|
| **Format** | JSON | JSON-LD |
| **Polymorfism** | Manuell hantering | Automatisk via variant |
| **Validering** | Begränsad | Omfattande kontraktvalidering |
| **Versionshantering** | Ingen | Schemafamilj-versionering |
| **rawData** | Ingen | Stöd för originaldata |
| **Paket** | `se.fk.mimer.producermodels` | `se.fk.mimer.codec` |

### Migrationssteg

1. **Uppdatera importer**:
   ```java
   // Gammalt
   import se.fk.mimer.producermodels.codec.ProducerCodec;
   
   // Nytt
   import se.fk.mimer.codec.Codec;
   import se.fk.mimer.codec.CodecFactory;
   ```

2. **Uppdatera serialiseringskod**:
   ```java
   // Gammalt
   ProducerCodec codec = new ProducerCodec();
   String json = codec.toJson(yrkande);
   
   // Nytt
   Codec codec = CodecFactory.createCodec();
   String jsonLd = codec.serialize(yrkande);
   ```

3. **Lägg till validering**:
   ```java
   // Nytt - alltid validera innan skickning
   try {
       codec.validate(dataleverans);
       String json = codec.serialize(dataleverans);
   } catch (ContractValidationException e) {
       // Hantera fel
   }
   ```

4. **Hantera polymorfism**:
   ```java
   // Nytt - polymorfism hanteras automatiskt
   Inkomst inkomst = codec.deserialize(jsonLd, Inkomst.class);
   // Inget behov av manuell variantkontroll
   ```

## ⚠️ Vanliga fel och lösningar

### Fel: Unknown type ID

**Orsak**: Klassen är inte registrerad i TypeRegistry

**Lösning**:
1. Kontrollera att klassen finns i `CodecRegistries.createTypeRegistry()`
2. Om det är en ny klass, lägg till den i registret
3. Bygg och installera modulen igen

### Fel: Variant not found

**Orsak**: Polymorf subklass är inte registrerad i VariantRegistry

**Lösning**:
1. Kontrollera att subklassen finns i `CodecRegistries.createVariantRegistry()`
2. Om det är en ny subklass, lägg till den i registret
3. Bygg och installera modulen igen

### Fel: Contract validation failed

**Orsak**: Payload eller transportwrapper uppfyller inte kontrakt

**Lösning**:
1. Kontrollera felmeddelandet för specifik information
2. Verifiera att alla obligatoriska fält finns
3. Kontrollera att typ-ID är korrekt format
4. Verifiera att datum är i rätt format (ISO-8601)

### Fel: JSON-LD processing error

**Orsak**: Ogiltig JSON-LD-struktur

**Lösning**:
1. Kontrollera att JSON har giltig JSON-LD-syntax
2. Verifiera att `@context` är korrekt definierad
3. Kontrollera att `@graph` har giltig struktur
4. Använd valideringsverktyg för att kontrollera JSON-LD

## 📞 Support och resurser

- **Huvud-README**: [mimer-datamodels README](../README.md)
- **v1-modelldokumentation**: [models-v1 README](../models-v1/README.md)
- **Legacy-dokumentation**: [models-legacy README](../models-legacy/README.md)
- **Changelog**: [Repositoryns changelog](../CHANGELOG.md)
- **Licens**: [Repositoryns licens](../LICENSE.md)

Vid frågor om codec, JSON-LD eller serialisering, hänvisa till:
- Javadoc för `Codec` gränssnittet
- Testklasser som innehåller användningsexempel
- Integrationstester för komplexa scenarier

## 📚 Relaterad dokumentation

- **[JSON-LD specifikation](https://json-ld.org/spec/)** - Officiell JSON-LD-specifikation
- **[Jackson-dokumentation](https://github.com/FasterXML/jackson)** - Jackson JSON-processeringsbibliotek
- **[Jakarta Bean Validation](https://beanvalidation.org/)** - Valideringsstandard
- **[UUID RFC](https://www.rfc-editor.org/rfc/rfc4122)** - UUID-standard

## 🔮 Framtida utveckling

### Planerade förbättringar

1. **Stöd för JSON-LD-fram och baklänkar**: Bättre hantering av relationer mellan objekt
2. **Avancerad validering**: Schema-baserad validering med JSON Schema
3. **Komprimering**: Stöd för komprimering av stora payloads
4. **Signering**: Integrering med signering för säkerhet
5. **Schemafamilj-migration**: Verktyg för att migrera data mellan schemafamiljer

### Deprecation plan

- **Q4 2026**: Varningar vid användning av legacy-codec
- **Q2 2027**: Legacy-codec markeras som deprecated
- **Q4 2027**: Legacy-codec tas bort från repository
