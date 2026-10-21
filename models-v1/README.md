# Models v1 - Schemafamilj 1.0

Denna modul innehåller **v1 datamodeller** för Mimer-systemet, som representerar den första stabila schemafamiljen.

## 📚 Översikt

Modulen `models-v1` tillhandahåller Java-datamodeller som representerar domänentiteter som används i Mimer-dataleveranser. Dessa modeller är designade för att:

- Stödja JSON-LD-serialisering/deserialisering
- Möjliggöra validering av inkommande data
- Erbjuda typ säkerhet för domänentiteter
- Stödja polymorfism där det behövs

## 🏗️ Modellstruktur

### Kärndomäner

Modellerna är organiserade efter domänområden:

#### 1. **Yrkande (Ansökningar)**

- `Yrkande` - Huvudentitet för ansökning
- `Yrkandestatus` - Status typer för ansökningar
- `Avsiktstyp` - Avsikts typer
- `RollIYrkande` - Roller i ansökningar (polymorf)
  - `Yrkanderoll` - Typer av ansökningsroller

#### 2. **Person (Personer)**

- `FysiskPerson` - Fysisk person
- `Funktionar` - Tjänsteman
- `EnskildNaringsidkare` - Ensam näringsidkare
- `Persontyp` - Person typ enum

#### 3. **Organisation**

- `Organisation` - Organisationsentitet
- `Organisationsenhet` - Organisatorisk enhet
- `OrganisationsForm` - Organisationsform typer
- `OrganisationsIdentitet` - Organisationsidentitet

#### 4. **Inkomst (Inkomst)**

- `Inkomst` - Basklass för inkomst (polymorf)
  - `InkomstAvTjanst` - Inkomst från anställning
  - `InkomstAvNaringsverksamhet` - Inkomst från näringsverksamhet
  - `InkomstAvKapital` - Inkomst från kapital

- `Anstallning` - Anställningsinformation
- `Bisyssla` - Bisyssla information
- `Ersattning` - Ersättnings typer och perioder

#### 5. **Handlaggning (Handläggning)**

- `Handlaggning` - Handläggningsentitet
- `Uppgift` - Uppgift/uppdrag
- `Tjansteanteckning` - Tjänsteanteckning
- `Regelutfall` - Regeluppföljningsresultat

#### 6. **SakfragaStallningstagande (Ställningstagande i ärende)**

- `Stallningstagande` - Basklass för ställningstagande
  - `StallningstagandeIHandlaggningen` - Ställningstagande i handläggning
  - `StallningstagenInkomst` - Inkomstställningstagande
  - `StallningstagenKostnad` - Kostnadsställningstagande
  - `StallningstagenBosattningOchEllerArbeteISverige` - Bosättnings-/arbetsställningstagande
  - `StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner` - Kvalificeringsställningstagande
  - `StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner` - Synnerliga skäl-ställningstagande

#### 7. **TjanstgoringITotalforsvaret (Tjänstgöring i totalförsvaret)**

- `TjanstgoringITotalforsvaret` - Tjänstgöring i totalförsvaret

#### 8. **DTOs (Dataöverföringsobjekt)**

- `Dataleverans` - Dataleveranswrapper
- `Metadata` - Leveransmetadata

---

## 📊 Modellberoenden

### Nyckelrelationer

```mermaid
classDiagram
    class Yrkande {
        +List~RollIYrkande~ roller
        +List~Handlaggning~ handlaggningar
        +List~SakfragaStallningstagande~ sakfragaStallningstaganden
    }

    class Handlaggning {
        +List~Uppgift~ uppgifter
    }

    class Uppgift {
        +Tjansteanteckning tjansteanteckning
        +Regelutfall regelutfall
    }

    class Person {
        <<abstract>>
    }

    class FysiskPerson {
        +Adress adress
    }

    class Inkomst {
        <<abstract>>
    }

    Yrkande "1" *-- "0..*" Handlaggning
    Handlaggning "1" *-- "0..*" Uppgift
    Uppgift "1" -- "0..1" Tjansteanteckning
    Uppgift "1" -- "0..1" Regelutfall
    Yrkande "1" *-- "0..*" SakfragaStallningstagande
```

### Polymorfa typer

Följande klasser använder polymorfism:

- **Inkomst** - Basklass för olika inkomsttyper
  - `InkomstAvTjanst`
  - `InkomstAvNaringsverksamhet`
  - `InkomstAvKapital`

- **RollIYrkande** - Basklass för ansökningsroller
  - `Yrkanderoll` och dess subtyper

- **Stallningstagande** - Basklass för ställningstagande
  - Olika specialiserade ställningstagandetyper

---

## 📋 Begränsningar och validering

### Valideringsannotationer

Modellerna använder Jakarta Bean Validation-annotationer:

- `@ValidFysiskPerson` - Anpassad validering för fysiska personer
- `@NotNull`, `@Size`, `@Pattern` - Standard JSR-380-annotationer
- `@Valid` - Rekursiv validering av inbäddade objekt

### Exempel: FysiskPerson Validering

```java
@ValidFysiskPerson
public class FysiskPerson extends Person {
    @NotNull
    @Size(min = 10, max = 12)
    private String personnummer;
    
    @Valid
    private Adress adress;
    
    // ... andra fält
}
```

### Anpassade validerare

- `FysiskPersonValidator` - Validerar data för fysiska personer
- Ytterligare validerare kan läggas till vid behov

---

## 🔄 Schemafamiljskontrakt

### Versionsinformation

- **Schemafamilj**: 1.0
- **Typ-ID-mönster**: `urn:fk:typ:<TypNamn>:1.0`
- **JSON-LD @type**: `fk:<TypNamn>`

### Policy för breaking changes

Breaking changes i modellstrukturen kräver:

1. Skapande av en ny schemafamilj (t.ex. `models-v2`)
2. Nytt typ-ID-mönster (t.ex. `urn:fk:typ:<TypNamn>:2.0`)
3. Parallellt stöd för båda familjerna under övergångsperioden

Icke-breaking changes (lägga till valfria fält) kan göras inom samma schemafamilj.

---

## 📦 Beroenden

### Kompilationsberoenden

- Jackson-bibliotek (för JSON-behandling)
- Java UUID-generator
- Lombok (för kodgenerering)

### Testberoenden

- JUnit 5
- Hibernate Validator
- Mockito
- Glassfish Jakarta API

---

## 🧪 Testning

### Teststruktur

Tester är organiserade efter domän:

- `se.fk.mimer.datamodel.v1.test.yrkande` - Ansöknings tester
- `se.fk.mimer.datamodel.v1.test.handlaggning` - Handläggningstester
- `se.fk.mimer.datamodel.v1.test.produkt` - Produkt tester
- `se.fk.mimer.datamodel.v1.validation` - Valideringstester

### Körning av tester

```bash
# Kör alla tester
gradle :models-v1:test

# Kör specifik testklass
gradle :models-v1:test --tests "se.fk.mimer.datamodel.v1.test.yrkande.YrkandeValidationTest"

# Generera testtäckningsrapport
gradle :models-v1:jacocoTestReport
```

### Testdata

Testdata lagras i:
- `src/test/resources/dataobjects/` - JSON testfiler
- Testfixtures i `test-fixtures-v1` modul

---

## 📝 Användningsexempel

### Skapa ett Yrkande

```java
Yrkande yrkande = new Yrkande();
yrkande.setYrkandeId(UUID.randomUUID());
yrkande.setAvsikt(Avsiktstyp.FORSTA_GANG);
yrkande.setYrkandestatus(Yrkandestatus.INKOMMET);

// Lägg till en person
FysiskPerson person = new FysiskPerson();
person.setPersonnummer("198001011234");
person.setFornamn("John");
person.setEfternamn("Doe");

// Lägg till roller
yrkande.addRoll(new Yrkanderoll(RollIYrkande.ANSOKANDE, person));
```

### Validering

```java
ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
Validator validator = factory.getValidator();

Set<ConstraintViolation<Yrkande>> violations = validator.validate(yrkande);
if (!violations.isEmpty()) {
    throw new MimerModelsException("Validering misslyckades", violations);
}
```

---

## 📚 API-dokumentation

Genererad Javadoc finns tillgänglig i:
- `build/docs/javadoc/` - Efter att ha kört `gradle javadoc`

Nyckelklasser är dokumenterade med:
- Fältsbeskrivningar
- Förklaringar av begränsningar
- Användningsexempel

---

## 🔄 Migrationsguide

### Från Legacy-modeller

Vid migration från `models-legacy` till `models-v1`:

1. **Uppdatera importer**: Ersätt `se.fk.mimer.producermodels` med `se.fk.mimer.datamodel`
2. **Uppdatera fältnamn**: Vissa fältnamn kan ha ändrats för konsistens
3. **Lägg till validering**: De nya modellerna inkluderar mer omfattande validering
4. **Uppdatera typ-ID**: Använd `urn:fk:typ:<TypNamn>:1.0` istället för legacy-identifierare

### Exempel på migration

```java
// Gammalt (legacy)
import se.fk.mimer.producermodels.FysiskPerson;

// Nytt (v1)
import se.fk.mimer.datamodel.person.FysiskPerson;
```

---

## 📞 Support och resurser

- **Föräldra repository**: [mimer-datamodels README](../README.md)
- **Changelog**: [Repositoryns changelog](../CHANGELOG.md)
- **Licens**: [Repositoryns licens](../LICENSE.md)

Vid frågor om specifika modeller eller valideringsregler, hänvisa till Javadoc eller testklasser som ofta innehåller användningsexempel.
