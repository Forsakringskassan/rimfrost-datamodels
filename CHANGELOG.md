# Changelog

## 1.1.0

- Datum: 2026-11-25
- Branch: `feature/DST-460-nonnull-verifiering-i-datamodellerna`

**Ändringar**
- Flera 'tom'-fält är inte längre nullable, främst märkbart i SakfragaStallningstagande.tom().

**Nytt**
- NonNull verifiering under compile, dvs bygget failar nu om ett NonNull markerat fält är lämnat som null någonstans. Tyvärr finns inte biblioteken för att få feedback direkt vid kodning uppe på FKs Nexus.

## 1.0.11

- Datum: 2026-11-09
- Branch: `feature/DST-844-stavfel-i-nullcheck`

**Ändringar**
- Stavfelsfix

## 1.0.10

- Datum: 2026-11-09
- Branch: `feature/DST-767-uppdatera-referensdatat`

**Ändringar**
- Ta in ändringar från version 0.5.13 in till develop.

## 1.0.9

- Datum: 2026-11-04
- Branch: `feature/DST-718-objekten-ingang-och-sakfragetyp-ska-tas-bort-fran-modellerna`

**Borttaget**
- Spökklasser som legat kvar sedan vi gjorde om referensdatahanteringen borttagna med sina tester. Ingang, Sakfragetyp och Produkt är klasserna i fråga.

## 1.0.8

- Datum: 2026-11-03
- Branch: `feature/DST-649-fylla-i-organisationsenhet-for-produkttyper`

**Ändringar**
- Lagt till organisationsenheter

## 1.0.7

- Datum: 2026-10-22
- Branch: `feature/update-models-to-new-utils-that-do-not-use-resteasy`

**Ändringar**
- Stegat dependency på rdl-utils för att byta ut http-problem från resteasy till quarkiverse

## 1.0.6

- Datum: 2026-10-22
- Branch: `feature/DST-314-andra-obligatoriska-falt-i-beslutsrader`

**Ändringar**
- Tagit bort avserSakfragaStallningstaganden och gjort beslutsutfallstyp och avslutstyp till icke-optional

## 1.0.5

- Datum: 2026-10-20
- Branch: `feature/DST-634-nytt-objekt-för-kvalificering-för-SFB`
- Branch: `feature/DST-635-uppdatera-objekt-för-kvalificering-för-SFB`

**Ändringar**
- Lagt till ett nytt ställningstagande, bytt namn på objekt och fält

## 1.0.4

- Datum: 2026-10-19
- Branch: `feature/DST-556-tillat-kategori-0`

**Ändringar**
- Tillåt `kategori = 0` för Utförare för att stödja äldre data där kategori saknas.
- Uppdaterade tester så att `0–4` är giltiga värden och värden utanför intervallet ger fel.

## 1.0.3

- Datum: 2026-10-13
- Branch: `feature/DST-556-byt-punkt-till-kategori`

**Ändringar**
- Bytt namn på fältet `punkt` till `kategori` i legacy-modellen `Utforare`.
- Lagt till hantering av historiska `Utforare` där fältet `kategori` saknas.

## 1.0.2

- Datum: 2026-10-09
- Branch: `feature/DST-532-skapa-varden-for-produkttyp-ingangstyp-och-sakfragatyp-for-forsvarsformaner`

**Ändringar**
- Lagt till Försäkringsförmåners Produkttyper, Ingångstyper och Sakfrågetyper.
- Lagt till NA som organisationsenhet för FK.
- Rensat ut v2 modulernas readme's från gammal info.


## 1.0.1

- Datum: 2026-10-01
- Branch: `feature/DST-516-skapa-v2-modul-av-models-codec-och-fixtures`

**Ändringar**
- Bumpar upp version för att få pipeline complain steget att sluta complaina på en version som inte existerar?

## 1.0.0

- Datum: 2026-10-01
- Branch: `feature/DST-516-skapa-v2-modul-av-models-codec-och-fixtures`

**Nytt**
- V2 moduler av Models, Codec och Fixtures.

**Ändringar**
- Major version 1.0.0

## 0.6.5

- Datum: 2026-09-28
- Branch: `feature/DST-582-fixa-mappning-via-objectmapper-i-models`

**Ändringar**
- Ändrat namn på ErbjudnaDatamangder och ErbjudnaDatamangdsgrupper till ErbjudnaDatamangderEnum och ErbjudnaDatamnangdsgrupperEnum.

## 0.6.4

- Datum: 2026-09-25
- Branch: `feature/bugfix-nsp-ingangstyp-throws-errors`

**Ändringar**
- Changelog uppdateringar för fixar

## 0.6.3

- Datum: 2026-09-23
- Branch: `feature/DST-538-nsp-ingangstyp`

**Ändringar**
- Se `0.5.10`

## 0.6.2

- Datum: ?
- Branch: ?

**Ändringar**
?

## 0.6.1

- Datum: 2026-09-09
- Branch: `feature/fix-codec-registration`

**Bugfix**:
- Lagt till `ErbjudnaDatamangder.class` och `ErbjudnaDatamangdsgrupper.class` i [CodecRegistries.java](codec-v1/src/main/java/se/fk/mimer/codec/registry/CodecRegistries.java)

## 0.6.0

- Datum: 2026-09-08
- Branch: `feature/DST-442-uppdatera-referensdata-stallningstagnainkomsttyper`

**Ändringar**:

- Uppdaterat referensdata ENUMs för `StallningstagenInkomsttyper` och `StallningstagenKostnadstyper` till att följa rätt format (med id, version, namn och kod).
- Påverkar enbart de som jobbar med _Ställningstaganden_

**Bugfix**
- tjanstgjoring -> tjanstgoring

## 0.5.13

- Datum: 2026-11-02
- Branch: `feature/DST-767-uppdatera-referensdatat`

**Ändringar**
- Rättat till felskrivningar i referensdata för Bidragsspärrstyper. Endast ändrat i "namn"-fältet.

## 0.5.12

- Datum: 2026-09-25
- Branch: `feature/bugfix-nsp-ingangstyp-throws-errors`

**Ändringar**
- Revertat ändringar mellan `0.5.4` och `0.5.10` för att det ska fungera i QA och prod

## 0.5.11

- Datum: 2026-09-23
- Branch: `feature/DST-538-nsp-ingangstyp-fix-produkttyp`

**Ändringar**:
- Sakfrågetypen `NARSTAENDEPENNING` pekar nu på produkttypen `NARSTAENDEPENNING`

## 0.5.10

- Datum: 2026-09-23
- Branch: `feature/DST-538-nsp-ingangstyp`

**Ändringar**:
- Lagt till ingångstyp och produkttyp för närståendepenning samt pekat om sakfrågetypen för närståendepenning från ansökan-om-sjukpenning till ansökan-om-närståendepenning

## 0.5.9

- Datum: 2026-08-28
- Branch: `feature/DST-62-koppla-objekt-mot-en-fysisk-person-eller-person-enbart-med-ett-kundid`

**Ändringar**:
- Ändrat `FysiskPerson` till `Persontyp` i objekt för Tjänstgöring för totalförsvarspliktiga
- Påverkar enbart FTT

## 0.5.8

- Datum: 2026-08-26
- Branch: `feature/DST-245-justering-i-modellen-for-tjanstgoring-i-totalforsvaret`

**Ändringar**
- Uppdaterat objekt för Tjänstgöring för totalförsvarspliktiga
  - Ändrat namn på referensdatamängerna och fälten i huduv-objektet
  - Uppdaterat formatet på referens-data enums så att själva enumen innehåller id, version, namn och kod
  - Lags till ny referensdatamängd för livscykelstatus

## 0.5.5

- Datum: 2026-08-14
- Branch: `feature/DST-376-spara-klassificeringar-for-utforare-i-fritidskortets-register`

**Ändringar**
- Legacy flödets Utforare-klass har fått ett nytt fält som UFR behövde.


## 0.5.4

- Datum: 2026-08-04
- Branch: `feature/DST-341-formansarendeId-nullable`

**Ändringar**
- `formansarendeId` kan nu vara null.

## 0.5.3

- Datum: 2026-07-09
- Branch: `feature/DST-326-uppdatera-berakningsgrund`

**Borttaget**
- Klassen `Berakningsgrund` är borttagen. Detta var ett överflödigt lager-på-lager klass.

**Ändringar**
- `Ersattning` pekar nu direkt på Berakningsgrunder-enumkonstanter.

## 0.5.2

- Datum: 2026-07-06
- Branch: `feature/DST-318-skriv-om-topojo-metoden-i-codec`

**Ändringar**:
- `toPojo` returnerar nu en generic `<T> T` istället för `object` så att man slipper göra casting själv.

## 0.5.1

- Datum: 2026-07-01
- Branch: `feature/DST-235-fix-loading-of-example-json`

**Ändringar**:
- Generera exempel json filerna till `/resource`
- Skapat hjälp funktioner för att ladda filerna

## 0.5.0

- Datum: 2026-06-30
- Branch: `feature/DST-66-bryta-ut-fixtures`

**Ändringar**:
- Skapat ny module för test data: `test-fixtures-v1`
- Bytt package för DTOerna i _models-v1_ från `/fixtures/dto` till `/dto`
- Generera json-ld fil från våra fixtures

## 0.4.10

- Datum: 2026-06-29
- Branch: `feature/DST-306-models-uppdatera-stallningstagandetyper`

**Ändringar**:
- Tog bort onödig klass `Stallningstagandetyp`
- Lagt till konstruktor och parametrar i enumet `Stallningstagandetyper`
  - `Stallningstagande` objektet pekar nu direkt på en `Stallningstagandetyper` enum

## 0.4.9

- Datum: 2026-06-26
- Branch: `feature/DST-250-undersok-saknar-labels-for-enum-noderna-i-grafen`

**Ändringar**:
- Förenklat registrering av klasser i CodecRegistries samt implementerat tester
- Fixat så att enums nu taggas i json-ldn vilket löser dublett och "missing labels" problemet i neo4j

## 0.4.8

- Datum: 2026-06-25
- Branch: `feature/DST-60-codec-fixa-faltkollision-i-nodetraverser`

**Ändringar**:
- Gjort om mappningen i `FieldToClassMapBuilder` till `Map<String, Map<String, Class<?>>>` med strukturen
  `deklarerande klass → (fältnamn → fälttyp)`. Varje fält indexeras under den
  klass som faktiskt deklarerar det.
- `NodeTraverser` fick en hjälpmetod som vid traversering vandrar upp
  arvshierarkin från den faktiska klassen mot `Object` tills rätt fälttyp hittas.
  Det garanterar att subklasser hittar ärvda fält, och att fält med samma namn i
  olika klasser aldrig kan kollidera.

## 0.4.7

Datum: 2026-06-24

Ändringar
- Rättade till buggar i flera subklasser av SakfragaStallningstagande.

## 0.4.6

Datum: 2026-06-24

Ändringar
- Rättade felstavning i Sakfragetyper enumet.

## 0.4.5

Datum: 2026-06-22

Ändringar
- Lade till Berakningsgrund in i CodecRegistries.

## 0.4.4

Datum: 2026-06-18

Hotfix
- Vissa objekt pekade fortfarande på dataobjektet Organisation när de skulle peka på enumet Organisationer.
- Lade till vissa saknade Fixtures.

## 0.4.3

Datum: 2026-06-15

Nytt
- Organisationsenheter och Organisationer representeras nu via Enumkonstanter i enumarna Organisationsenheter och Organisationer.

Ändringar
- Yrkande pekar på enumet Ingangstyper istället för en Ingang. Detta skapar en automatisk referenskedja via enumkonstanterna.
- SakfragaIHandlaggningen pekar på Sakfragetyper enumet istället för Sakfragetyp. Detta skapar en automatisk referenskedja via enumkonstanter.
- Uppdaterat Sakfragetyper, Produkttyper och Ingangstyper enumen med referenskedjor.

## 0.4.2

Datum: 2026-06-10

Nytt
- Ingangstyp enumrad för Bidragssparr.
- Produkttyp enumrad för Bidragssparr.

Ändringar
- Ändrat i referensdata IRIer. "gron" byttes till "fk-arende".
- Ändrat namn på BSPTyper till Bidragssparrstyper.
- Ändrat referens i Bidragssparr-objektet att peka på Bidragssparrstyper istället för BSPGrupp.
- Ändrat Yrkande-objektet att bara peka på en Ingangstyp istället för objektet Ingang.
- Bytt namn i Bidragssparr-objektets "feltyp" fält till "utredningstyp".
- Rättat till fel namn i referensdataenumet Bidragssparrstyper.

Borttaget
- Objektet BSPGrupp är borttaget.

## 0.4.1

Datum: 2026-06-10

Nytt
- Fixtures har blivit utökade att ha med allting från datamodellen. Varenda objekt har nu en Fixture för att enkelt skapa upp dummy-data för.
- Det finns en JSON fil att kika på för exempel på ett komplett Yrkande-objekt i JSON format. Hittas i models-v1/se/fk/mimer/datamodels/fixtures/examplejson/YrkandeExempelJSON.json.

## 0.4.0

Datum 2026-05-29
- Tagit bort transitiva beroenden i Codec och Models

## 0.3.0

Datum: 27-05-2026

Nytt
- BidragssparrValidationTest utökas med tester för BidragssparrAndringsinformation relationen.
- BidragssparrValidationTest utökas med tester för att säkerställa serialisering och deserialisering.
- ErsattningValidationTest utökas med tester för att säkerställa serialisering och deserialisering.

Ändringar
 - Flyttade "Fixtures" från tester till ett eget paket. Det går nu lätt att med hjälp av dessa skapa dummyklasser som är precis tillräckligt ifyllda för att användas i kod och testning.
 - Användandet av Fixtures i codec-v1-modulen går nu via dessa Fixtures, inte sina egna.
 - Mindre ändringar i ett handfull modeller. Syftet är att ha liknande namnkonvention med variabler överallt.
 - Uppdaterat flera av modellobjekten att följa Informationsmodell 0.98 som den såg ut 20-05-2026 14:00.
 - Uppdaterat Fixtures att följa dessa ändringar.
 - Uppdaterat testerna att följa dessa ändringar.
 - Formatet av referensdata har ändrats i de platser det behövs för att få BSP-flödet att fungera. Restrerande referensdata enumar ändras senare.


## 0.2.10

Datum: 2026-05-22

Nytt
 - Lagt till CHANGELOG.md för att lättare hålla koll på vad som ändras mellan versionerna.

Ändringar
 - Lagt till hantering av subklasser för Jackson, serialisering ska nu kunna göras på subklasser.
 - Lagt till hantering för ovanstående i de interna serialiserarna (Codec-v1).