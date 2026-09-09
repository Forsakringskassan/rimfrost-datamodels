# Test-fixtures v1 - Testdata och Fixtures

Denna modul innehåller **testfixtures och testverktyg** för Mimer-datamodeller version 1. Test-fixtures-v1 underlättar skapande av testdata och ger ett konsistent sätt att skapa komplexa testobjekt utan manuell konfiguration.

## 📚 Översikt

### Syfte

Test-fixtures-v1 är designad för att:

- **Förenkla testskrivning**: Snabbt skapa komplexa testobjekt med en rad kod
- **Garantera konsistens**: Alla testobjekt skapas med samma standardvärden
- **Minska kodduplicering**: Gemensamma fixtures används över hela testbasen
- **Underlätta underhåll**: Ändringar i testdata görs på ett ställe
- **Erbjuda exempeldata**: JSON- och JSON-LD-exempel för dokumentation och integrationstester

### Arkitektur

Fixtures är byggda kring följande principer:

1. **Delade instanser**: Alla fixtures skapar samma objektinstanser för att undvika fragmentering
2. **Hierarkisk struktur**: Fixtures är organiserade efter domänområden
3. **Standardvärden**: Varje fixture har fördefinierade standardvärden som kan anpassas
4. **Immutabilitet**: Skapade objekt är oftast immutabla för att undvika oavsiktliga ändringar

## 🔧 Core Komponenter

### 1. **Fixtures**

Fixtures är organiserade efter domänområden:

- **PersonFixtures**: Skapar personobjekt (FysiskPerson, Funktionar, etc.)
- **OrganisationsFixtures**: Skapar organisationsobjekt
- **YrkandeFixtures**: Skapar ansökningsobjekt och relaterade entiteter
- **InkomstFixtures**: Skapar inkomstobjekt (InkomstAvTjanst, InkomstAvNaringsverksamhet, etc.)
- **HandlaggningFixtures**: Skapar handläggningsobjekt
- **ProduktFixtures**: Skapar produktrelaterade objekt
- **MetadataFixtures**: Skapar metadata och transportobjekt

### 2. **ExampleJsonLoader**

Huvudklassen för att ladda JSON- och JSON-LD-exempel:

```java
public class ExampleJsonLoader {
    public static String loadYrkandeJSON();
    public static String loadYrkandeJSONLD();
    public static String loadFysiskPersonJSON();
    // ... fler metoder för andra entiteter
}
```

### 3. **TestUtil**

Hjälpmetoder för testning:

```java
public class FixtureUtil {
    public static UUID createTestUUID();
    public static LocalDate createTestDate();
    public static String createTestPersonnummer();
    // ... fler hjälpmetoder
}
```

## 📦 Importera som testberoende

### Gradle

Lägg till i din `build.gradle`:

```gradle
testImplementation "se.fk.mimer:test-fixtures-v1:${version}"
```

### Maven

Lägg till i din `pom.xml`:

```xml
<dependency>
    <groupId>se.fk.mimer</groupId>
    <artifactId>test-fixtures-v1</artifactId>
    <version>${version}</version>
    <scope>test</scope>
</dependency>
```

## 🚀 Användning

### Grundläggande användning

```java
import se.fk.mimer.fixtures.person.PersonFixtures;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;

public class MinTest {
    @Test
    public void testYrkandeSkapande() {
        // Skapa en fysisk person
        FysiskPerson person = PersonFixtures.createFysiskPerson();
        
        // Skapa ett yrkande
        Yrkande yrkande = YrkandeFixtures.createYrkande();
        
        // Verifiera
        assertNotNull(yrkande);
        assertNotNull(yrkande.getYrkandeId());
        assertEquals(Yrkandestatus.INKOMMET, yrkande.getYrkandestatus());
    }
}
```

### Avancerad användning

```java
import se.fk.mimer.fixtures.person.PersonFixtures;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.fixtures.organisation.OrganisationsFixtures;

public class AvanceradTest {
    @Test
    public void testKomplextYrkande() {
        // Skapa en person med anpassat namn
        FysiskPerson person = PersonFixtures.createFysiskPerson("Olivia", "Andersson");
        
        // Skapa en organisation
        Organisation org = OrganisationsFixtures.createOrganisation("123456-7890");
        
        // Skapa ett yrkande med specifik avsikt
        Yrkande yrkande = YrkandeFixtures.createYrkande(
            Avsiktstyp.FORSTA_GANG,
            Yrkandestatus.INKOMMET
        );
        
        // Lägg till roller
        yrkande.addRoll(new Yrkanderoll(RollIYrkande.ANSOKANDE, person));
        yrkande.addRoll(new Yrkanderoll(RollIYrkande.AVSTANDSPERSON, org));
        
        // Verifiera
        assertEquals(2, yrkande.getRoller().size());
    }
}
```

### Använda ExampleJsonLoader

```java
import se.fk.mimer.utils.ExampleJsonLoader;

public class JsonTest {
    @Test
    public void testJsonLdDeserialisering() {
        // Ladda JSON-LD-exempel
        String jsonLd = ExampleJsonLoader.loadYrkandeJSONLD();
        
        // Deserialisera med codec
        Codec codec = CodecFactory.createCodec();
        Yrkande yrkande = codec.deserialize(jsonLd, Yrkande.class);
        
        // Verifiera
        assertNotNull(yrkande);
        assertNotNull(yrkande.getYrkandeId());
    }
    
    @Test
    public void testJsonExempel() {
        // Ladda JSON-exempel
        String json = ExampleJsonLoader.loadFysiskPersonJSON();
        
        // Använd JSON för integrationstester
        assertTrue(json.contains("personnummer"));
        assertTrue(json.contains("fornamn"));
    }
}
```

### Skapa anpassade fixtures

```java
import se.fk.mimer.fixtures.person.PersonFixtures;
import se.fk.mimer.fixtures.utils.FixtureUtil;

public class AnpassadTest {
    @Test
    public void testAnpassadPerson() {
        // Skapa en person med specifika värden
        FysiskPerson person = PersonFixtures.createFysiskPersonBuilder()
            .medPersonnummer("198001011234")
            .medFornamn("Anna")
            .medEfternamn("Karlsson")
            .medFodelsedatum(LocalDate.of(1980, 1, 1))
            .medAdress("Storgatan 1", "123 45", "Stockholm")
            .build();
        
        // Verifiera
        assertEquals("198001011234", person.getPersonnummer());
        assertEquals("Anna", person.getFornamn());
    }
}
```

## 📋 Tillgängliga Fixtures

### PersonFixtures

```java
// Grundläggande skapande
FysiskPerson createFysiskPerson();
Funktionar createFunktionar();
EnskildNaringsidkare createEnskildNaringsidkare();

// Anpassat skapande
FysiskPerson createFysiskPerson(String fornamn, String efternamn);
FysiskPerson createFysiskPersonBuilder();
```

### OrganisationsFixtures

```java
// Grundläggande skapande
Organisation createOrganisation();
Organisationsenhet createOrganisationsenhet();

// Anpassat skapande
Organisation createOrganisation(String organisationsnummer);
Organisation createOrganisationBuilder();
```

### YrkandeFixtures

```java
// Grundläggande skapande
Yrkande createYrkande();
Beslut createBeslut();

// Anpassat skapande
Yrkande createYrkande(Avsiktstyp avsikt, Yrkandestatus status);
Yrkande createYrkandeBuilder();

// Relaterade fixtures
Yrkanderoll createYrkanderoll(RollIYrkande rollTyp, Person person);
```

### InkomstFixtures

```java
// Grundläggande skapande
InkomstAvTjanst createInkomstAvTjanst();
InkomstAvNaringsverksamhet createInkomstAvNaringsverksamhet();
InkomstAvKapital createInkomstAvKapital();

// Anpassat skapande
InkomstAvTjanst createInkomstAvTjanstBuilder();
Anstallning createAnstallning();
```

### HandlaggningFixtures

```java
// Grundläggande skapande
Handlaggning createHandlaggning();
Uppgift createUppgift();
Tjansteanteckning createTjansteanteckning();

// Anpassat skapande
Handlaggning createHandlaggningBuilder();
Uppgift createUppgift(Uppgiftsstatustyp status);
```

### MetadataFixtures

```java
// Transportobjekt
Dataleverans createDataleverans(Object payload, String producentId, String korrelationsId);
Metadata createMetadata();

// Anpassat skapande
Dataleverans createDataleveransBuilder();
```

## 📝 Användningsexempel

### Exempel 1: Test av validering

```java
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.datamodel.validation.FysiskPersonValidator;

public class Valideringstest {
    @Test
    public void testYrkandeValidering() {
        // Skapa ett giltigt yrkande
        Yrkande yrkande = YrkandeFixtures.createYrkande();
        
        // Validera
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        
        Set<ConstraintViolation<Yrkande>> violations = validator.validate(yrkande);
        
        // Verifiera att inga valideringsfel finns
        assertTrue(violations.isEmpty());
    }
}
```

### Exempel 2: Test av serialisering/deserialisering

```java
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.codec.Codec;
import se.fk.mimer.codec.CodecFactory;

public class Serialiseringstest {
    @Test
    public void testRoundTrip() {
        // Skapa ett yrkande
        Yrkande original = YrkandeFixtures.createYrkande();
        
        // Serialisera
        Codec codec = CodecFactory.createCodec();
        String jsonLd = codec.serialize(original);
        
        // Deserialisera
        Yrkande deserialiserat = codec.deserialize(jsonLd, Yrkande.class);
        
        // Verifiera att de är lika
        assertEquals(original.getYrkandeId(), deserialiserat.getYrkandeId());
        assertEquals(original.getAvsikt(), deserialiserat.getAvsikt());
        assertEquals(original.getYrkandestatus(), deserialiserat.getYrkandestatus());
    }
}
```

### Exempel 3: Test av polymorfism

```java
import se.fk.mimer.fixtures.inkomst.InkomstFixtures;
import se.fk.mimer.datamodel.inkomst.Inkomst;

public class Polymorfismtest {
    @Test
    public void testInkomstPolymorfism() {
        // Skapa olika inkomsttyper
        Inkomst inkomst1 = InkomstFixtures.createInkomstAvTjanst();
        Inkomst inkomst2 = InkomstFixtures.createInkomstAvNaringsverksamhet();
        Inkomst inkomst3 = InkomstFixtures.createInkomstAvKapital();
        
        // Verifiera att de är olika typer
        assertTrue(inkomst1 instanceof InkomstAvTjanst);
        assertTrue(inkomst2 instanceof InkomstAvNaringsverksamhet);
        assertTrue(inkomst3 instanceof InkomstAvKapital);
        
        // Verifiera att de alla är Inkomst
        assertTrue(inkomst1 instanceof Inkomst);
        assertTrue(inkomst2 instanceof Inkomst);
        assertTrue(inkomst3 instanceof Inkomst);
    }
}
```

### Exempel 4: Integrationstest med JSON-LD

```java
import se.fk.mimer.utils.ExampleJsonLoader;
import se.fk.mimer.codec.Codec;
import se.fk.mimer.codec.CodecFactory;

public class Integrationstest {
    @Test
    public void testJsonLdIntegration() {
        // Ladda JSON-LD-exempel
        String jsonLd = ExampleJsonLoader.loadYrkandeJSONLD();
        
        // Deserialisera
        Codec codec = CodecFactory.createCodec();
        Yrkande yrkande = codec.deserialize(jsonLd, Yrkande.class);
        
        // Verifiera strukturen
        assertNotNull(yrkande);
        assertNotNull(yrkande.getYrkandeId());
        assertNotNull(yrkande.getAvsikt());
        assertNotNull(yrkande.getYrkandestatus());
        
        // Verifiera att det följer kontrakt
        try {
            codec.validatePayload(jsonLd);
            assertTrue(true, "JSON-LD validerad");
        } catch (ContractValidationException e) {
            fail("JSON-LD validering misslyckades: " + e.getMessage());
        }
    }
}
```

## 🧪 Teststruktur

### Testorganisation

Tester är organiserade efter domän:

- `se.fk.mimer.fixtures.person` - Personrelaterade tester
- `se.fk.mimer.fixtures.organisation` - Organisationsrelaterade tester
- `se.fk.mimer.fixtures.yrkande` - Ansökningsrelaterade tester
- `se.fk.mimer.fixtures.inkomst` - Inkomstrelaterade tester
- `se.fk.mimer.fixtures.handlaggning` - Handläggningsrelaterade tester
- `se.fk.mimer.utils` - Testverktyg och hjälpklasser

### Körning av tester

```bash
# Kör alla tester
gradle :test-fixtures-v1:test

# Kör specifik testklass
gradle :test-fixtures-v1:test --tests "se.fk.mimer.fixtures.person.PersontypClassesValidationTest"

# Generera testtäckningsrapport
gradle :test-fixtures-v1:jacocoTestReport
```

## 📦 Beroenden

### Kompilationsberoenden

- **Models v1**: De faktiska modellerna som fixtures skapar
- **Codec v1**: För serialisering/deserialisering i exempel
- **Lombok**: För kodgenerering
- **Jackson**: För JSON-processering

### Testberoenden

- **JUnit 5**: Testramverk
- **Mockito**: Mockning för tester
- **Hibernate Validator**: Valideringslogik
- **AssertJ**: Fluent assertions

## 🔄 Migration från manuell testdata

### Varför migrera?

Migration från manuell testdata till fixtures ger följande fördelar:

- **Konsistens**: Alla tester använder samma standardvärden
- **Underhåll**: Ändringar i testdata görs på ett ställe
- **Läsbarhet**: Testkod blir kortare och mer läsbar
- **Kvalitet**: Minskar risken för fel i testdata
- **Dokumentation**: Fixtures fungerar som dokumentation för giltiga objektstrukturer

### Migrationssteg

1. **Identifiera manuell testdata**: Hitta alla platser där testobjekt skapas manuellt
2. **Ersätt med fixtures**: Byta ut manuell skapande mot fixture-anrop
3. **Anpassa vid behov**: Använd builder-mönstret för specifika behov
4. **Uppdatera tester**: Se till att tester fortfarande täcker samma scenarier

### Exempel på migration

#### Gammalt (manuellt):

```java
@Test
public void testGammalt() {
    FysiskPerson person = new FysiskPerson();
    person.setPersonnummer("198001011234");
    person.setFornamn("Test");
    person.setEfternamn("Person");
    
    Adress adress = new Adress();
    adress.setGatuadress("Testgatan 1");
    adress.setPostnummer("12345");
    adress.setPostort("Teststad");
    person.setAdress(adress);
    
    // Testlogik...
}
```

#### Nytt (med fixtures):

```java
@Test
public void testNytt() {
    FysiskPerson person = PersonFixtures.createFysiskPerson("Test", "Person");
    
    // Testlogik...
}
```

## ⚠️ Vanliga fel och lösningar

### Fel: NullPointerException vid användning av fixtures

**Orsak**: Fixture returnerar null för ett förväntat fält

**Lösning**:
1. Kontrollera att fixture har skapats korrekt
2. Verifiera att alla beroenden är på plats
3. Använd builder-mönstret för att säkerställa att alla fält är satta

### Fel: Testobjekt saknar förväntade värden

**Orsak**: Fixture använder standardvärden som inte matchar testscenariot

**Lösning**:
1. Använd builder-mönstret för att anpassa specifika fält
2. Skapa en anpassad fixture-metod om standardvärdena inte är lämpliga
3. Överväg att bidra med en ny fixture-metod till test-fixtures-v1

### Fel: Fixtures skapar fragmenterade objekt

**Orsak**: Olika fixtures skapar olika instanser av samma objekt

**Lösning**:
1. Använd samma fixture-instans för hela testet
2. Fixtures är designade för att dela objekt, så detta bör inte hända
3. Rapportera buggen om du tror att fixtures inte fungerar som avsett

### Fel: JSON-LD-exempel är ogiltiga

**Orsak**: JSON-LD-exempel har blivit föråldrade

**Lösning**:
1. Kontrollera att du använder senaste versionen av test-fixtures-v1
2. Rapportera problemet till maintainers
3. Använd ExampleJsonLoader för att generera nya exempel

## 📞 Support och resurser

- **Huvud-README**: [mimer-datamodels README](../README.md)
- **v1-modelldokumentation**: [models-v1 README](../models-v1/README.md)
- **Codec-dokumentation**: [codec-v1 README](../codec-v1/README.md)
- **Legacy-dokumentation**: [models-legacy README](../models-legacy/README.md)
- **Changelog**: [Repositoryns changelog](../CHANGELOG.md)
- **Licens**: [Repositoryns licens](../LICENSE.md)

Vid frågor om fixtures, testdata eller ExampleJsonLoader, hänvisa till:
- Testklasser som innehåller användningsexempel
- Javadoc för fixture-klasser
- Integrationstester för komplexa scenarier

## 📚 Relaterad dokumentation

- **[JUnit 5-dokumentation](https://junit.org/junit5/)** - Testramverk
- **[Mockito-dokumentation](https://site.mockito.org/)** - Mockning-bibliotek
- **[AssertJ-dokumentation](https://assertj.github.io/doc/)** - Assertions-bibliotek
- **[Lombok-dokumentation](https://projectlombok.org/)** - Kodgenerering

## 🔮 Framtida utveckling

### Planerade förbättringar

1. **Flere fixtures**: Utöka täckningen till fler modeller och scenarier
2. **Anpassningsbara standardvärden**: Möjlighet att konfigurera standardvärden globalt
3. **Mer komplexa scenarier**: Fixtures för vanliga komplexa testscenarier
4. **Dokumentationsverktyg**: Automatisk generering av dokumentation från fixtures
5. **Integration med testramverk**: Bättre stöd för populära testramverk

### Bidra till fixtures

Om du har behov av nya fixtures eller förbättringar:

1. **Skapa en issue**: Beskriv ditt behov i repositoryns issue-tracker
2. **Förslag på förbättringar**: Skicka en pull request med dina ändringar
3. **Dokumentera**: Se till att alla nya fixtures är väl dokumenterade
4. **Testa**: Inkludera tester för nya fixtures

## 📝 Tips för effektiv användning

1. **Använd builder-mönstret**: För anpassade testobjekt med specifika värden
2. **Dela fixtures**: Använd samma fixture-instanser över hela testet för konsistens
3. **Kombinera fixtures**: Kombinera flera fixtures för att skapa komplexa scenarier
4. **Dokumentera anpassningar**: Kommentera varför du använder anpassade värden
5. **Uppdatera vid ändringar**: Se till att uppdatera testdata när modeller ändras
6. **Använd JSON-LD-exempel**: För integrationstester och dokumentation
