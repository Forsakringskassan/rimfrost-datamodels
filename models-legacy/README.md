# Models-legacy - Äldre Datamodeller

Denna modul innehåller **äldre datamodeller** från tidigare implementationer av Mimer-systemet. Dessa modeller saknar formell schemafamilj-versionering och betraktas som **legacy**.

## 📚 Översikt

### Syfte med legacy-moduler

Legacy-modellerna finns kvar för följande skäl:

1. **Bakåtkompatibilitet**: Tillåter befintliga system att fortsätta fungera utan omedelbar omarbetning
2. **Gradvis migration**: Möjliggör stegvis övergång till nya versionshanterade modeller
3. **Historisk data**: Underlättar läsning och bearbetning av äldre dataleveranser som används legacy-modellerna
4. **Referens**: Ger en referenspunkt för hur modeller har utvecklats över tid

## ⚠️ Varför inte använda legacy-modeller?

Legacy-modellerna rekommenderas **inte** för nya implementationer eller utveckling av nya funktioner. Anledningarna:

- **Ingen versionshantering**: Modeller saknar formell schemafamilj-versionering
- **Begränsad stöd**: Inga garanterade uppdateringar eller förbättringar
- **Ingen validering**: Saknar omfattande valideringslogik som finns i v1-modellerna
- **Komplexitet**: Svårare att underhålla parallellt med nya modeller
- **Framtida fas ut**: Legacy-modellerna kommer eventuellt att fasas ut när alla system har migrerat till versionshanterade modeller

## 🔄 Migrationsguide

### Varför migrera?

Migration från legacy-modeller till `models-v1` ger följande fördelar:

- **Stabil versionshantering**: Klara regler för breaking changes
- **Bättre validering**: Omfattande valideringslogik för alla modeller
- **Polymorfism**: Stöd för polymorfa typer och arvshierarkier
- **JSON-LD-stöd**: Optimerad för JSON-LD-serialisering/deserialisering
- **Framtida säkerhet**: Garanterad stöd och utveckling

### Migrationssteg

#### 1. Bedöm beroenden

Identifiera alla platser där legacy-modeller används:

```bash
# Sök efter importer från legacy-moduler
grep -r "import se.fk.mimer.producermodels" --include="*.java" .
```

#### 2. Uppdatera importer

Ersätt legacy-importer med motsvarande v1-importer:

```java
// Gammalt (legacy)
import se.fk.mimer.producermodels.FysiskPerson;
import se.fk.mimer.producermodels.Organisation;
import se.fk.mimer.producermodels.Kundbehov;

// Nytt (v1)
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.Kundbehov;
```

#### 3. Uppdatera fältnamn och struktur

Vissa fältnamn och strukturer har ändrats för bättre konsistens och klarhet:

| Legacy-fält | v1-fält | Kommentar |
|-------------|---------|-----------|
| `personNummer` | `personnummer` | Svensk stavning |
| `orgNummer` | `organisationsnummer` | Mer beskrivande |
| `fromDatum` | `from` | Enklare namn |
| `tomDatum` | `tom` | Enklare namn |
| `ansokan` | `yrkande` | Svensk terminologi |

#### 4. Lägg till validering

v1-modellerna inkluderar omfattande validering. Se till att:

```java
// Lägg till valideringsannotationer
@ValidFysiskPerson
public class MinEntitet {
    @NotNull
    @Size(min = 10, max = 12)
    private String personnummer;
    
    @Valid
    private Adress adress;
    
    // ... andra fält
}
```

#### 5. Uppdatera typ-ID

Använd nya typ-ID-mönster för v1:

```java
// Gammalt (legacy)
String typeId = "urn:fk:typ:Yrkande";  // Ingen versionsinformation

// Nytt (v1)
String typeId = "urn:fk:typ:Yrkande:1.0";  // Versionerad
```

#### 6. Uppdatera testkod

Testfixtures och testdata måste också uppdateras:

```java
// Gammalt (legacy)
FysiskPerson person = new FysiskPerson();
person.setPersonNummer("198001011234");

// Nytt (v1)
FysiskPerson person = new FysiskPerson();
person.setPersonnummer("198001011234");
```

### Exempel: Fullständig migration

#### Gammal kod (legacy):

```java
import se.fk.mimer.producermodels.FysiskPerson;
import se.fk.mimer.producermodels.Organisation;

public class GamlaTjansten {
    public void behandlaAnsokan(FysiskPerson person, Organisation org) {
        // Behandlingslogik
        String personNummer = person.getPersonNummer();
        String orgNummer = org.getOrgNummer();
        
        // Skapa ansokan
        Ansokan ansokan = new Ansokan();
        ansokan.setPersonNummer(personNummer);
        ansokan.setFromDatum("2024-01-01");
        ansokan.setTomDatum("2024-12-31");
    }
}
```

#### Ny kod (v1):

```java
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.yrkande.Yrkande;

public class NyTjansten {
    public void behandlaYrkande(FysiskPerson person, Organisation org) {
        // Behandlingslogik
        String personnummer = person.getPersonnummer();
        String organisationsnummer = org.getOrganisationsnummer();
        
        // Skapa yrkande
        Yrkande yrkande = new Yrkande();
        yrkande.setYrkandeId(UUID.randomUUID());
        yrkande.setAvsikt(Avsiktstyp.FORSTA_GANG);
        yrkande.setYrkandestatus(Yrkandestatus.INKOMMET);
        
        // Lägg till period
        Period period = new Period();
        period.setFrom(LocalDate.parse("2024-01-01"));
        period.setTom(LocalDate.parse("2024-12-31"));
        yrkande.setPeriod(period);
    }
}
```

## 📋 Jämförelse mellan legacy och v1

### Legacy-modeller (models-legacy)

- **Versionshantering**: Ingen formell versionshantering
- **Validering**: Begränsad valideringslogik
- **Polymorfism**: Ingen stöd för polymorfa typer
- **JSON-LD**: Ingen optimalisering för JSON-LD
- **Typ-ID**: Inget versionerat typ-ID
- **Paketstruktur**: `se.fk.mimer.producermodels`

### v1-modeller (models-v1)

- **Versionshantering**: Formell schemafamilj-versionering (1.0, 2.0, etc.)
- **Validering**: Omfattande valideringslogik med Bean Validation
- **Polymorfism**: Fullt stöd för polymorfa typer och arvshierarkier
- **JSON-LD**: Optimerad för JSON-LD-serialisering/deserialisering
- **Typ-ID**: Versionerat typ-ID (`urn:fk:typ:<TypNamn>:1.0`)
- **Paketstruktur**: `se.fk.mimer.datamodel` (organiserat efter domän)

## 🛠️ Verktyg för migration

### 1. Migrationsskript

För att underlätta migrationen finns ett enkelt skript för att identifiera och ersätta importer:

```bash
# Kör migrationsskriptet
./gradlew :models-legacy:migrateImports
```

### 2. Testfixtures

Använd testfixtures från `test-fixtures-v1` för att skapa testdata:

```java
import se.fk.mimer.fixtures.person.PersonFixtures;
import se.fk.mimer.fixtures.organisation.OrganisationsFixtures;

public class MinTest {
    @Test
    public void testYrkandeSkapande() {
        FysiskPerson person = PersonFixtures.createFysiskPerson();
        Organisation org = OrganisationsFixtures.createOrganisation();
        
        // Testlogik
    }
}
```

### 3. Javadoc

Läs Javadoc för v1-modeller för detaljerad information om nya klasser och metoder:

```bash
# Generera Javadoc för v1
gradle :models-v1:javadoc

# Öppna Javadoc
open models-v1/build/docs/javadoc/index.html
```

## ⏱️ Tidsplan för fas ut

| Phase | Status | Beskrivning |
|-------|--------|-------------|
| **Nu** | Aktiva legacy-modeller | Legacy-modeller finns men rekommenderas inte för ny utveckling |
| **Q4 2026** | Varning | Kompilervarningar vid användning av legacy-modeller |
| **Q2 2027** | Deprecation | Legacy-modeller markerade som deprecated |
| **Q4 2027** | Fas ut | Legacy-modeller tas bort från repository |

## 📞 Support och resurser

- **Huvud-README**: [mimer-datamodels README](../README.md)
- **v1-dokumentation**: [models-v1 README](../models-v1/README.md)
- **Changelog**: [Repositoryns changelog](../CHANGELOG.md)
- **Licens**: [Repositoryns licens](../LICENSE.md)

Vid frågor om migration eller specifika modeller, kontakta repositoryns maintainers eller kolla befintlig dokumentation och testexempel.

## 📝 Tips för framgångsrik migration

1. **Starta med testkod**: Migrera testkod först för att säkerställa att nya modeller fungerar som förväntat
2. **Modul för modul**: Migrera en modul i taget för att minimera risker
3. **Använd testfixtures**: Testfixtures från `test-fixtures-v1` underlättar skapande av testdata
4. **Dokumentera ändringar**: Dokumentera alla ändringar i migrationsprocessen
5. **Testa validering**: Se till att nya valideringsregler uppfylls
6. **Uppdatera dokumentation**: Uppdatera all relaterad dokumentation efter migration
