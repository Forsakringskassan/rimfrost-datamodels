## 0.3.2

Nytt
- Fixtures har blivit utökade att ha med allting från datamodellen. Varenda objekt har nu en Fixture för att enkelt skapa upp dummy-data för.
- Det finns en JSON fil att kika på för exempel på ett komplett Yrkande-objekt i JSON format. Hittas i models-v1/se/fk/mimer/datamodels/fixtures/examplejson/YrkandeExempelJSON.json.

## 0.3.1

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