# Mimer-Datamodels

Detta repository innehåller datamodeller och codec för transport, lagring och återläsning av dataleveranser inom Mimer.

## 📚 Översikt

Arkitekturen är designad för att:

- möjliggöra stabil versionshantering av datamodeller
- stödja parallella schemafamiljer
- möjliggöra replay och reprocess av historisk data
- kunna utveckla transportformatet utan att ändra domänmodeller
- separera transportkontrakt, modellkontrakt och artifact-versioner

Datamodellerna och codecen används både när data levereras till Mimer och när data hämtas från rådatalagret.

---

## 🔧 Repositorystruktur

Repositoryt innehåller fyra typer av moduler:

### 1. **Legacy-modeller** (`models-legacy`)

Innehåller äldre datamodeller från tidigare implementationer. Dessa modeller saknar formell schemafamilj-versionering och betraktas som legacy.

### 2. **Versionerade modellfamiljer** (`models-v1`, `models-v2`, etc.)

Varje modul representerar en **schemafamilj**. Modeller inom samma schemafamilj delar samma semantiska kontrakt och version.

### 3. **Versionerade codecs** (`codec-v1`, `codec-v2`, etc.)

Implementerar serialisering och deserialisering för respektive modellfamilj. Codec ansvarar för:

- serialisering till JSON-LD
- deserialisering från JSON-LD
- polymorfism via `variant`
- konstruktion av JSON-LD payloadstruktur
- encoding av payload
- tolkning av transportwrappern (`Dataleverans`)

### 4. **Versionerad testdata** (`test-fixtures-v1`)

Innehåller testfixtures och verktyg för att skapa testobjekt. Erbjuder:

- enkel skapande av komplexa testobjekt
- delade dataträd för att undvika fragmentering
- JSON- och JSON-LD-exempel-filer

---

## 📦 Bygga projektet

### Förutsättningar

- Java 21 (eller senare)
- Gradle 9.3 (eller senare)
- Maven repository-autentiseringsuppgifter (för publicering)

### Byggkommandon

```bash
# Bygg alla moduler
gradle build

# Bygg specifik modul
gradle :models-v1:build
gradle :codec-v1:build

# Kör tester
gradle test

# Generera Javadoc
gradle javadoc

# Bygg och publicera artifact

gradle publish
```

### Byggoutput

Artifact byggs till:
- `models-v1/build/libs/models-v1-{version}.jar`
- `codec-v1/build/libs/codec-v1-{version}.jar`
- `test-fixtures-v1/build/libs/test-fixtures-v1-{version}.jar`

---

## 📋 Schemafamiljer

Datamodeller är organiserade i **schemafamiljer** (t.ex. `models-v1`, `models-v2`, etc.).

### Identifiering av schemafamilj

Varje graf-nod identifieras med två fält som har olika syften.

#### `@type` - semantisk typ för JSON-LD-konsumenter

Format: `domän:KlassNamn` (t.ex. `fk:Yrkande`)

- `@type` är ett standard JSON-LD-fält som expanderas via `@context` till en fullständig IRI
- Det används av JSON-LD-verktyg och semantiska konsumenter för att förstå vad noden representerar
- Det beskriver **vad** noden är semantiskt

#### `meta:typeId` - versionerad typidentifierare för codec

Format: `urn:fk:typ:<TypNamn>:<SchemaFamilj>` (t.ex. `urn:fk:typ:Yrkande:1.0`)

- `meta:typeId` är ett internt fält som codec använder för att:
  - avgöra vilken schemafamilj payloaden tillhör (1.0, 2.0 etc.)
  - välja rätt modellversion vid deserialisering
  - möjliggöra replay av historisk data oavsett aktuell modellversion

### Varför två fält?

`@type` är stabilt och beskriver **vad** noden är semantiskt, det ändras inte mellan schemafamiljer. `meta:typeId` är versionerat och beskriver **hur** noden ska tolkas tekniskt. Detta gör att samma typ kan utvecklas över tid utan att bryta semantiken: ett `Yrkande` är alltid ett `Yrkande` (`@type`), men dess struktur kan skilja sig mellan version 1.0 och 2.0 (`meta:typeId`).

---

## 📦 Datlagring

Dataleveranser lagras i två delar.

### 1. Payload

Payload lagras i **S3** som:
> UTF-8-kodade bytes som representerar ett JSON-LD dokument.

Payload innehåller själva domändatan och identifierar vilken schemafamilj som används via `typeId`.

### 2. Metadata

Metadata för varje leverans lagras separat i **Cassandra**.

Metadata innehåller exempelvis:

```json
{
  "producentId": "SJP",
  "korrelationsId": "xyz-123",
  "transportVersion": "1.0",
  "createdAt": "2025-04-22T14:26:00+02:00"
}
```

Fullständig metadatastruktur definieras av `Datalverans`-DTO:n.

---

## 🔄 Versionsstrategi

Systemet använder tre typer av versioner.

### 1) Artifact-version (SemVer)

Versionen på biblioteken.
Exempel: `models-v1: 1.6.10`, `codec-v1: 1.6.10`.
Artifact-versionen används för dependecy management.

I nuläget publiceras `models-v1` och `codec-v1` med samma artifact-version för att det ska vara tydligt vilka som hör ihop.

### 2) Modellversion (schemafamilj)

Modellversionen identifieras i payload via `typeId`.

Alla artifact-versioner inom samma schemafamilj implementerar samma kontrakt. Detta betyder att om vi har ex: `models-v1: 1.0.0` och `models-v1: 1.6.10` så implementerar båda schemafamilj **1.0**.

Breaking changes i modellen kräver ny schemafamilj.

### 3) Transportversion

Transportversionen anger versionen av transportwrappern (`Dataleverans`).

Exempel: `transportVersion=1.0`

Transportversion styr hur wrappern ska tolkas, inte hur payloadens modeller ska tolkas.

---

## 🔄 Replay och långsiktig kompabilitiet

Payload lagras i rådatalagret i sin ursprungliga form.

Vid replay:

1. bytes läses från S3
2. payload deserialiseras
3. `typeId` identifierar schemafamilj
4. rätt modellfamilj används (`models-v1`, `models-v2`)

Detta gör att historiska payloads alltid kan återprocessas även efter att nya schemafamiljer införts.

---

## 📚 Dokumentationslänkar

- **[Models v1 Dokumentation](models-v1/README.md)** - Detaljerad dokumentation av v1-modeller, inklusive modellstruktur, beroenden, begränsningar och användningsexempel
- **[Models-legacy Dokumentation](models-legacy/README.md)** - Dokumentation om legacy-modeller och migrationsguide till v1
- **[Codec v1 Dokumentation](codec-v1/README.md)** - Dokumentation om serialisering, deserialisering, JSON-LD och hur man använder codec
- **[Test-fixtures v1 Dokumentation](test-fixtures-v1/README.md)** - Dokumentation om testfixtures, hur man importerar och använder fixtures samt ExampleJsonLoader
- **[Changelog](CHANGELOG.md)** - Release-historik och ändringar
- **[License](LICENSE.md)** - Licensinformation

---

## 🛠️ Utvecklingsriktlinjer

### Lägga till en ny klass

1. Registrera i `CodecRegistries.createTypeRegistry()`
2. Om polymorfisk subklass: registrera i `CodecRegistries.createVariantRegistry()`
3. Om polymorfisk basklass: lägg till i `VariantInjectingSerializerModifier`

### Ta bort en klass

1. Ta bort från `CodecRegistries.createTypeRegistry()`
2. Om polymorfisk subklass: ta bort från `CodecRegistries.createVariantRegistry()`
3. Om polymorfisk basklass: ta bort från `VariantInjectingSerializerModifier`

### Lägga till/tar bort fält

- `FieldToClassMapBuilder` hanterar detta automatiskt via reflection
- Om fältet är ett objekt/array, verifiera att klassen är registrerad i TypeRegistry

---

## 📞 Support

Vid frågor och problem, vänligen kontakta repositoryns maintainers eller kolla befintlig dokumentation.
