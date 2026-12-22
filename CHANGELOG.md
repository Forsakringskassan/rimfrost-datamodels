## 0.0.1 (2026-12-22)

### Other changes

**moved config from settings.gradle to build.gradle**


[99167](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/99167254ab5259d) lunemi-fk *2026-12-22 14:58:22*

**added plugin config for gradle bundle from gradle-conventions**


[ae2db](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/ae2db10fcbd6873) lunemi-fk *2026-12-22 14:50:48*

**tried adding gradle plugins in a build script from gradle conventions**


[8f928](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/8f928fc90248ef8) lunemi-fk *2026-12-22 14:30:32*

**tried using the bundle-gradle-release instead of my own publish**


[e0495](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e04956f83aaa6bc) lunemi-fk *2026-12-22 14:12:29*

**reverted token and actor**


[e91b4](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e91b47c0d8502fc) lunemi-fk *2026-12-22 14:01:58*

**changed read to write permission for contents**


[6a081](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/6a0816b17984a16) lunemi-fk *2026-12-21 13:18:07*

**changed secret name of actor**


[e168b](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e168ba306dca0dd) lunemi-fk *2026-12-21 10:18:24*

**tried adding a secret for token and actor**


[da288](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/da288b6ba9d5768) lunemi-fk *2026-12-21 10:10:03*

**upgraded actions checkout version to same as Forsakringskassan**


[5a5cd](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/5a5cd4c8e5b5355) lunemi-fk *2026-12-21 09:16:22*

**bumped to v6 since I saw that Forsakringskassan/.github/... uses that**


[59c56](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/59c5627a5b3d3f4) lunemi-fk *2026-12-21 09:10:57*

**Stegat setup-java till v5 eftersom jag fick deprecation warning i loggen.**


[b915f](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/b915fbccd6a0af9) lunemi-fk *2026-12-21 08:47:25*

**Cleanup fk references (#3)**

* chore: removed legacy models 
* updated maven repository in test fixtures 
* build: replace version catalog with explicit dependencies 
* Co-authored-by: Copilot &lt;223556219+Copilot@users.noreply.github.com&gt; 
* moved version declarations to a versions.gradle 
* Updated publishing task in all build gradle files 
* --------- 
* Co-authored-by: Copilot &lt;223556219+Copilot@users.noreply.github.com&gt; 

[eb7f4](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/eb7f4125290e187) lunemi-fk *2026-12-21 08:41:11*

**Pull request #101: feature: NonNull verifieringar på plats, tester och fixtures anpassade och kompletterade.**

* Merge in RDL/mimer-datamodels from feature/DST-460-nonnull-verifiering-i-datamodellerna to develop 
* Squashed commit of the following: 
* commit 2b89dbf2b6a27da245507f658cbb456a40769450 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 30 10:51:26 2026 +0100 
* feature: uniform version validering, ett par ID valideringar när String id 
* commit a0043ca55a9b039f406060d3e81b89dd0fce5df3 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Nov 26 14:15:16 2026 +0100 
* feature: en int hade fått NonNull, whops 
* commit fa4be00f15acb6b03c27908f804f71cdae4d78eb 
* Merge: 1147682 9033595 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Nov 26 14:08:42 2026 +0100 
* Merge branch &#x27;develop&#x27; into feature/DST-460-nonnull-verifiering-i-datamodellerna 
* # Conflicts: 
* #	CHANGELOG.md 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/roller/Yrkanderoll.java 
* commit 1147682157adf4c8ebecd639d6326e42b8028294 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Nov 26 14:05:19 2026 +0100 
* feature: NonNull verifieringar på plats, tester och fixtures anpassade och kompletterade. 

[3ab49](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/3ab490169baf873) Riki Rhen *2026-11-30 11:13:51*

**Pull request #100: Fixar stavfel från cam't till can't**

* Merge in RDL/mimer-datamodels from feature/DST-844-stavfel-i-nullcheck to develop 
* Squashed commit of the following: 
* commit a7295dce684de0e3d38218cf70a705256eccb257 
* Author: Sebastian Fröberg &lt;u66143609@inv990000006021.sfa.se&gt; 
* Date:   Thu Nov 26 09:52:20 2026 +0100 
* Fixar stavfel från cam&#x27;t till can&#x27;t 

[90335](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/9033595fd70ef54) Sebastian Fröberg *2026-11-26 12:57:30*

**Pull request #98: Feature/DST-767 uppdatera referensdatat**

* Merge in RDL/mimer-datamodels from feature/DST-767-uppdatera-referensdatat to develop 
* Squashed commit of the following: 
* commit 5d8c3840da5e59cf04e24e075599a583e714d5c2 
* Author: Emil Lundell &lt;emil.lundell@forsakringskassan.se&gt; 
* Date:   Mon Nov 9 12:40:40 2026 +0100 
* Applied suggestion 
* commit effd5862ac51686f76aa6801db4c53bb2070fff4 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 9 11:22:27 2026 +0100 
* feature: Spökklasser borta. 
* commit 8d9fefb1afbf2d5f4ade0610c34b4c2952ace132 
* Merge: 4d01564 e60cb50 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 9 11:21:10 2026 +0100 
* Merge branch &#x27;develop&#x27; into feature/DST-767-uppdatera-referensdatat 
* # Conflicts: 
* #	gradle.properties 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit 4d015644a57f068761efdb9f5a01d59f6381bd4e 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 13:47:49 2026 +0100 
* feature: fixtures fixd 
* commit e713abe24f733f79a2f6ff4aff717747f9d6ef01 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 13:47:41 2026 +0100 
* feature: fixtures fixd 
* commit 4210944d1dad1929dc155645ecba832a6b1fa41d 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 13:45:36 2026 +0100 
* feature: chmod på gradlew, den ska pushas nu? 
* commit 43b222d984641dd7bb32e91a10f90187e5b33e73 
* Merge: eaee4b6 0523baa 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 13:42:52 2026 +0100 
* Merge branch &#x27;develop&#x27; into feature/DST-767-uppdatera-referensdatat 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/referensdata/forman/Ingangstyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/referensdata/forman/Produkttyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/referensdata/forman/Sakfragetyper.java 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit eaee4b6f90b138ca777cb455b42631e3a8cf42ac 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 11:13:08 2026 +0100 
* feature: typo 
* commit 158747a70d01674bb90cf75c9d58708fb4b19735 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Nov 2 11:12:02 2026 +0100 
* Kodändringar rolled back, bara namn denna gång för att inte bryta bakåtkompabilitet 
* commit 4be08c8bd94ffab3a8b2c555667ab8f389c53417 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 10:19:03 2026 +0100 
* feature: version bumps på ändrade konstanterna 
* commit 7c24165e64c596d845f3f1f32c1b6d582891f44f 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:32:40 2026 +0100 
* feature: Formatering + Fixture update 
* commit 2705c41e11a714ace785585d762a04c149cc4769 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:30:14 2026 +0100 
* feature: Boendetillägg 
* commit 8a062c612c29604b1c3e08899935a136ff433727 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:28:28 2026 +0100 
* feature: Bostadstillägg 
* commit 4580baa469d98abd670183018fb82c349367dddf 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:26:51 2026 +0100 
* feature: Närståendepenning 
* commit af356f4d491cd5b8fe711cf94b909d317f381fd5 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:24:13 2026 +0100 
* feature: Sjukpenning från arbetsskadeförsäkringen 
* commit af5a03b249506cb0da4f8b6cd03a525412af6360 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 30 08:20:47 2026 +0100 
* feature: Sjukpenning 27 kap 
* commit ae237bd6bfcb499eef3e82cae8c7b86dd9786ca5 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Oct 29 15:37:34 2026 +0100 
* feature: Rehabiliteringspenning från arbetsskadeförsäkringen 
* commit 0ed8ab45226ee543bfda442ecf22e387dac727ca 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Oct 29 15:34:59 2026 +0100 
* feature: Arbetsskadeersättning 
* commit ce79c4d9b0322a8c0393e9ec2a82e5a9162c4e54 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Oct 29 15:34:41 2026 +0100 
* feature: changelog och version bump 
* commit d0fbd23bc71769ea25565c4b150e73ad6827af22 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 09:54:57 2026 +0200 
* Revert changes between &#x60;0.5.4&#x60; and &#x60;0.5.10&#x60; 

[d9b5e](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/d9b5ed2dab000c6) Riki Rhen *2026-11-09 12:37:35*

**Pull request #99: feature: Spökklasser borta.**

* Merge in RDL/mimer-datamodels from feature/DST-718-objekten-ingang-och-sakfragetyp-ska-tas-bort-fran-modellerna to develop 
* Squashed commit of the following: 
* commit 839b93999129a99e2b2d83270a38aeefccb33a08 
* Author: u66142852 &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Nov 4 13:06:28 2026 +0100 
* feature: Spökklasser borta. 

[e60cb](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e60cb5009ac7eea) Riki Rhen *2026-11-09 10:17:24*

**Pull request #93: Feature/DST-649 fylla i organisationsenhet for produkttyper**

* Merge in RDL/mimer-datamodels from feature/DST-649-fylla-i-organisationsenhet-for-produkttyper to develop 
* Squashed commit of the following: 
* commit b34325b611782cddcb0f017ab6abb03a6caffe38 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Nov 3 15:49:03 2026 +0100 
* Ändrade IRI&#x27;erna a till att ha koden sist 
* commit 5aad3f9433c760750370e7439d8c9dbf1fdba05f 
* Merge: c7c7417 0523baa 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Nov 3 15:44:00 2026 +0100 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-649-fylla-i-organisationsenhet-for-produkttyper 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* commit c7c74171752155638cc5903a62d0d95a45f2601e 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Wed Oct 21 15:39:44 2026 +0200 
* Stavfel rättat 
* commit 5e285199e3ae2079500bebb6e04fb4e45066728a 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Wed Oct 21 15:37:11 2026 +0200 
* Stavfel rättat 
* commit cd8ea50c654f204c67a1a404162a17bad04b246b 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Wed Oct 21 12:58:56 2026 +0200 
* fixing merge conflict 
* commit a88a708b8c1851e1f850365cb1b1965dacf0b616 
* Merge: 0b29547 dc06da1 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Wed Oct 21 12:58:24 2026 +0200 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-649-fylla-i-organisationsenhet-for-produkttyper 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* commit 0b29547598d98ee23e3e0df2d31d5bebc0d002f1 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 19 13:37:57 2026 +0200 
* Adding changelog and versionbump 
* commit fc0e82b8ef8daa8468945b3d5f215aca12f8ba24 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 19 13:35:12 2026 +0200 
* DST-649 lade in organisationsenheter 

[4af71](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/4af71e71152ce18) Sebastian Fröberg *2026-11-03 15:02:09*

**Pull request #92: Feature/DST-664 type i datamodellen**

* Merge in RDL/mimer-datamodels from feature/DST-664-type-i-datamodellen to develop 
* Squashed commit of the following: 
* commit 6e57a0667d7117dc2c29d70a66428452e996b994 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 26 10:11:56 2026 +0100 
* adding exempelJSON 
* commit 4b75f7afa6972a9cd83b8ede004d10721fe0dbe7 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 26 10:09:28 2026 +0100 
* Cleanup, subklasser som extendar en huvudklass som redan implementerar DataModel är överflödig kod som inte gör något 
* commit ed97aad86361028b72a0e557e96a2e822eac4f1c 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 26 08:56:50 2026 +0100 
* merge conflict fix 
* commit 75e351ab306f4aa3dbc7cbd21ec360b4832efb6c 
* Merge: 09f0b3d 042f97c 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Mon Oct 26 08:54:48 2026 +0100 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-664-type-i-datamodellen 
* # Conflicts: 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/sakfragastallningstagande/SakfragaStallningstagande.java 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit 09f0b3db828bf8bf2d4193244bad30ce2db564cf 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Fri Oct 16 13:30:17 2026 +0200 
* adding exempelJSON 
* commit 404a6766847568d2ca6d97ca1ef862ca379269ae 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Fri Oct 16 13:24:05 2026 +0200 
* minifix wildcard import 
* commit 5d31706e2ef1abc86a385b0a4bcbc36fdd90325c 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Fri Oct 16 13:21:11 2026 +0200 
* DST-664 la la till p t typefält i datamodellen, ändrade abstrakta klasser till att ha subtypes och inte deduction, lade in testcase för gammal JSON 

[0523b](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/0523baa5dd64bdd) Sebastian Fröberg *2026-10-27 13:34:39*

**Pull request #97: updated rdl-utils to remove resteasy httpproblem frÃom legacy models.**

* Merge in RDL/mimer-datamodels from feature/update-models-to-new-utils-that-do-not-use-resteasy to develop 
* Squashed commit of the following: 
* commit 74d970fd69d8bc23676a2ee58e3190e6cd431f9f 
* Author: Lundell Emil (66132805) &lt;emil.lundell@forsakringskassan.se&gt; 
* Date:   Thu Oct 22 16:54:04 2026 +0200 
* bumped to 1.0.7 after rebase 
* commit 927f4aff70dcc7f7d5284b616989972b3145593f 
* Author: Lundell Emil (66132805) &lt;emil.lundell@forsakringskassan.se&gt; 
* Date:   Thu Oct 22 16:30:32 2026 +0200 
* updated rdl-utils to remove resteasy httpproblem frÃom legacy models. 

[042f9](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/042f97c4002eb91) Emil Lundell *2026-10-22 15:05:35*

**Pull request #96: DST-314 tog bort avserSakfragaStallningstaganden() och ändrade beslutsutfallstyp+avslutstyp till att vara obligatoriska**

* Merge in RDL/mimer-datamodels from feature/DST-314-andra-obligatoriska-falt-i-beslutsrader to develop 
* Squashed commit of the following: 
* commit 5c6b2011a797a998841e0f5949510dd887cec5e5 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Thu Oct 22 15:47:37 2026 +0200 
* DST-314 tog bort avserSakfragaStallningstaganden() och ändrade beslutsutfallstyp+avslutstyp till att vara obligatoriska 

[8ad6e](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/8ad6e9cc127d554) Sebastian Fröberg *2026-10-22 14:27:06*

**Pull request #95: DST-634 och DST-635, lade in nytt objekt och uppdaterade befintligt objekt med rätt namn**

* Merge in RDL/mimer-datamodels from feature/DST-634-nytt-objekt-for-kvalificering-for-SFB to develop 
* Squashed commit of the following: 
* commit 86b01c842e391ab43ad3fb198a90db667b9dc95a 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Wed Oct 21 10:49:25 2026 +0200 
* Adding new object to readme 
* commit 050aafc2158582ce9dc26d318e4c751670cb1487 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Oct 20 16:18:56 2026 +0200 
* sneaky wildcard import.... removed 
* commit ac7c77798cde35187e3c709900edb59d989ed3f8 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Oct 20 16:17:31 2026 +0200 
* Forgot subtypes entry in SakfragaStallningstagande.java, added now 
* commit 09171ea5400d000e42550946d856d49207167e5d 
* Merge: 0fd3f4c 7400e46 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Oct 20 15:51:06 2026 +0200 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-634-nytt-objekt-for-kvalificering-for-SFB 
* # Conflicts: 
* #	CHANGELOG.md 
* commit 0fd3f4cbb3445333830afa4be3722fdd7aecc4a4 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Oct 20 15:45:48 2026 +0200 
* DST-634 och DST-635, lade in nytt objekt och uppdaterade befintligt objekt med rätt namn 

[dc06d](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/dc06da1265df46d) Sebastian Fröberg *2026-10-21 10:35:01*

**Pull request #94: DST-556 Tillåt kategori 0 för äldre Utförare**

* Merge in RDL/mimer-datamodels from feature/DST-556-tillat-kategori-0 to develop 
* Squashed commit of the following: 
* commit 9f072bf2f28facb389cf79c213d43727a48b5c57 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Mon Oct 19 16:30:04 2026 +0200 
* DST-556 Tillåt kategori 0 för äldre Utförare 

[7400e](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/7400e46072200cc) Andrés Valdivia Vargas *2026-10-20 07:42:32*

**Pull request #90: DST-556 byt punkt till kategori för Utförare**

* Merge in RDL/mimer-datamodels from feature/DST-556-byt-punkt-till-kategori to develop 
* Squashed commit of the following: 
* commit 847c3ce3f00c22fd29414aed64c97f1ec4789398 
* Merge: 196ca3f c167070 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Tue Oct 13 17:12:55 2026 +0200 
* Update DST-556 with latest develop 
* commit 196ca3fd386a16e4ffb50e92e4018d3bb5d1f2b5 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Tue Oct 13 16:38:38 2026 +0200 
* Update DST-556 after final review 
* commit 50e041f41cddf2cbb0a5dcbb41da1d3c16893f08 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Mon Oct 12 15:27:13 2026 +0200 
* Update DST-556 after review 
* commit f1ef63199104200e635f6991ba052a4891692a02 
* Merge: 07a14b0 423e53c 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Mon Oct 12 15:20:36 2026 +0200 
* Update DST-556 with latest develop 
* commit 07a14b0fb0ef300382401bacc02f2cff404c6f68 
* Author: Andrés Valdivia Vargas &lt;andres.valdivia.vargas@forsakringskassan.se&gt; 
* Date:   Tue Oct 6 13:54:01 2026 +0200 
* DST-556 byt punkt till kategori för Utförare 

[e6c5a](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e6c5a53e189399b) Andrés Valdivia Vargas *2026-10-13 15:21:05*

**Pull request #91: feature: FTTs typer.**

* Merge in RDL/mimer-datamodels from feature/DST-532-skapa-varden-for-produkttyp-ingangstyp-och-sakfragatyp-for-forsvarsformaner to develop 
* Squashed commit of the following: 
* commit 3f1ec201d9943dec06258ea54c2e60ad19c830a0 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 9 15:11:18 2026 +0200 
* feature: FTTs typer. 

[c1670](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/c167070ffa2f5e9) Riki Rhen *2026-10-13 08:42:39*

**Pull request #89: Feature/DST-516 skapa v2 modul av models codec och fixtures**

* Merge in RDL/mimer-datamodels from feature/DST-516-skapa-v2-modul-av-models-codec-och-fixtures to develop 
* Squashed commit of the following: 
* commit 74501507ebed3bf6c726db5a4f0ac1b5e13dbf90 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Oct 5 10:46:37 2026 +0200 
* feature: patch version bump to get pipeline to stop complaining 
* commit 934d671246cbae39e6464e3370a5e65ba85875c7 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Oct 5 10:36:52 2026 +0200 
* feature: Clean out duplicate code from v2 modules. No reason to have it there in this PR. 
* commit f15d77081e968fc6d54ce25ba2e0d7bd99e8e59a 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 2 12:44:49 2026 +0200 
* feature: Major version 1.0.0 för att separera v1 och v2 modulernas utveckling 
* commit c760af56e2ea58ba6bde70a397df62db74a02575 
* Merge: 150054d b0cf45d 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Oct 2 12:42:11 2026 +0200 
* Merge branch &#x27;refs/heads/develop&#x27; into feature/DST-516-skapa-v2-modul-av-models-codec-och-fixtures 
* # Conflicts: 
* #	gradle.properties 
* commit 150054d2f4fce0730eb4fdfce3d508d3bfb1572e 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 09:49:07 2026 +0200 
* feature: shelf 

[423e5](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/423e53c19188589) Riki Rhen *2026-10-08 10:50:15*

**Pull request #88: Feature/DST-582 fixa mappning via objectmapper i models**

* Merge in RDL/mimer-datamodels from feature/DST-582-fixa-mappning-via-objectmapper-i-models to develop 
* Squashed commit of the following: 
* commit 2e452d2d91f0be39eb4a13ab932d23207f538724 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Sep 28 12:53:13 2026 +0200 
* feature: Bytt namn på ErbjudnaDatamangder och ErbjudnaDatamangdsgrupper 
* commit 4af962c13c815c27852274dcd14c78812a5181db 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Sep 28 12:49:15 2026 +0200 
* feature: shelf 

[b0cf4](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/b0cf45d21d49f37) Riki Rhen *2026-09-28 11:12:16*

**Pull request #87: Feature/bugfix nsp ingangstyp throws errors**

* Merge in RDL/mimer-datamodels from feature/bugfix-nsp-ingangstyp-throws-errors to develop 
* Squashed commit of the following: 
* commit f30c5b0a3e82a734f80d334dc57f745733537b5c 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 10:19:46 2026 +0200 
* Clean build 
* commit b467e05c51cf48b9d3d0ac8e50e7092bf7555ccc 
* Merge: 457f357 74257a7 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 10:18:11 2026 +0200 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/bugfix-nsp-ingangstyp-throws-errors 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit 457f357a78c918bb6127468fb4f38fc24277bcbe 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 10:01:14 2026 +0200 
* Clean build 
* commit d0fbd23bc71769ea25565c4b150e73ad6827af22 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Sep 25 09:54:57 2026 +0200 
* Revert changes between &#x60;0.5.4&#x60; and &#x60;0.5.10&#x60; 

[6227f](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/6227f29c8d061a7) Jack Florberg *2026-09-25 12:12:13*

**Pull request #85: feature/DST-538-nsp-ingangstyp**

* Merge in RDL/mimer-datamodels from feature/DST-538-nsp-ingangstyp to develop 
* Squashed commit of the following: 
* commit 7eb155fce42d3938a5fbb967e05f3cf95b57a522 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 15:34:03 2026 +0200 
* Clean build 
* commit ceecbef70b011ddf875358f418cd7f645fbc0744 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 15:29:08 2026 +0200 
* Pull request #86: feature/DST-538-nsp-ingangstyp-fix-produkttyp 
* Merge in RDL/mimer-datamodels from feature/DST-538-nsp-ingangstyp-fix-produkttyp to feature/DST-538-nsp-ingangstyp 
* Squashed commit of the following: 
* commit 62159678786a8b5adbf7949ec18a649cc5728dd1 
* Merge: ba04bb1 e1d5084 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 15:24:54 2026 +0200 
* Merge branch &#x27;feature/DST-538-nsp-ingangstyp&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-538-nsp-ingangstyp-fix-produkttyp 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit ba04bb132f009e5b44a185c4394bae7d08d427c1 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 15:20:10 2026 +0200 
* Update Produkttyp for sakfragetyp Narstaendepenning 
* commit e1d5084202c09a5887e4960c25b0be7e714b56fa 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 15:15:33 2026 +0200 
* Update Produkttyp for Narstaendepenning 
* commit 38cc30ccf20f960b5611f7fd8608693f32e34b2b 
* Merge: 8d37e16 a606899 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 13:55:21 2026 +0200 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/DST-538-nsp-ingangstyp 
* # Conflicts: 
* #	CHANGELOG.md 
* #	gradle.properties 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSON.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLD.json 
* #	test-fixtures-v1/src/main/resources/examplejson/YrkandeExempelJSONLDWithContext.json 
* commit 8d37e169b8c49ea20625ec6be5b483c805873cf3 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 23 13:44:58 2026 +0200 
* Fix referensdata for narstaendepenning 

[74257](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/74257a7e7f4b4d0) Jack Florberg *2026-09-23 13:47:40*

**Pull request #84: Återställt variabelnamn.**

* Merge in RDL/mimer-datamodels from feature/DST-339-Aterstall-variabelnamn to develop 
* Squashed commit of the following: 
* commit 614f845f3a8b1ce92d829d48590d44d9b917fa48 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Mon Sep 14 14:48:03 2026 +0200 
* Återställt variabelnamn. 

[a6068](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/a6068991e98770f) Sture Karlsson *2026-09-15 05:09:14*

**Pull request #83: feature/fix-codec-registration**

* Merge in RDL/mimer-datamodels from feature/fix-codec-registration to develop 
* Squashed commit of the following: 
* commit e3d504e533bfb10a88a626d8a50ee9c0f51a9a21 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Sep 9 15:53:41 2026 +0200 
* Fix missed registrations to CodecRegistries 

[de263](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/de2635e143e6eaf) Jack Florberg *2026-09-09 14:05:06*

**Pull request #80: Used Opencode to test capabilities for documenting existing internal repositorys**

* Merge in RDL/mimer-datamodels from feature/DST-317-documentation-improvement-opencode to develop 
* Squashed commit of the following: 
* commit c92c83697cb204b2f7677ab064005dc69c1fa642 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Wed Sep 9 13:42:22 2026 +0200 
* updated codec README 
* commit 5fdf2bf8bd48e0d182767af19289c9d6b3794eb4 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Thu Aug 27 15:01:50 2026 +0200 
* Used Opencode to test capabilities for documenting existing internal repositorys 

[60e1d](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/60e1d6d5ed9278e) Joar Henriksson *2026-09-09 11:57:45*

**Pull request #82: Feature/DST-442 uppdatera referensdata stallningstagnainkomsttyper**

* Merge in RDL/mimer-datamodels from feature/DST-442-uppdatera-referensdata-stallningstagnainkomsttyper to develop 
* Squashed commit of the following: 
* commit 751966879d3edcafa4bba24603e02493d91cfb19 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 12:30:31 2026 +0200 
* Json examples 
* commit 5f0ec728f845e2ecb7fad1847e1d7e339d2944ed 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 12:26:41 2026 +0200 
* tjanstgjoring -&gt; tjanstgoring. Spelling mistake 
* commit 4e2bc4bdf380a26f3c56b60d80eb322d5c6d3690 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 10:53:42 2026 +0200 
* Update CHANGELOG.md 
* commit 387192006d29600cd588ba6d2e62703ef2000ed5 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 10:51:03 2026 +0200 
* Update fixtures and CodecRegistries. Removed old files. Clean build 
* commit e5863ef84c8c383e8c6457768184d0854e4305ad 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 10:46:17 2026 +0200 
* Refactor SallningstagenInkomsttyper and StallningstagenKostandstyper to follow the correct enum sutrcture 
* commit bc1f9abd13b4dd3e049d8dd181a13692988fa844 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Sep 8 10:26:18 2026 +0200 
* Bump version 

[8a087](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/8a0878251ad77c5) Jack Florberg *2026-09-08 11:04:42*

**Pull request #81: Feature/DST-62 koppla objekt mot en fysisk person eller person enbart med ett kundid**

* Merge in RDL/mimer-datamodels from feature/DST-62-koppla-objekt-mot-en-fysisk-person-eller-person-enbart-med-ett-kundid to develop 
* Squashed commit of the following: 
* commit 68953e2295e7f638d0abfc944f185cd600b1cf38 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Aug 28 13:39:21 2026 +0200 
* Change FysiskPerson till Persontyp 
* commit e9b2361076ba0e178cf9be1e5f9ca7682e017525 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Aug 28 13:33:29 2026 +0200 
* Bump version 

[cb373](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/cb3734a948e3de2) Jack Florberg *2026-08-31 06:36:46*

**Pull request #79: Feature/DST-245 justering i modellen for tjanstgoring i totalforsvaret**

* Merge in RDL/mimer-datamodels from feature/DST-245-justering-i-modellen-for-tjanstgoring-i-totalforsvaret to develop 
* Squashed commit of the following: 
* commit 4823ea9d8227e0116d82b9218299464086cc4928 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 13:20:38 2026 +0200 
* Successful build 
* commit 26cc257fa00d229b51f659408caab1b9048b54b1 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 13:19:04 2026 +0200 
* Update CHANGELOG.md 
* commit 5baecfe73faca703e11f2a152ee60923fca52234 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 13:16:47 2026 +0200 
* Add @Getters for enum fields 
* commit d32f3d88af4dcc53438187d5d934cfc55e1e3734 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 13:16:02 2026 +0200 
* Update object TjanstgoringITotalforsvaret with new referencedata that follows our standard format. Removed unnecessary classes. Update fixtures. 
* commit e8b4f7c2b6ab75aed0ec2683c19014f85bc94f9c 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 10:38:57 2026 +0200 
* Bump version 

[14e38](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/14e38ac3a9894ef) Jack Florberg *2026-08-27 06:46:53*

**Pull request #78: Bytt namn på klasser pga GraphQL namnkonflikt med enum:ar.**

* Merge in RDL/mimer-datamodels from feature/DST-339-Namnbyte-klasser to develop 
* Squashed commit of the following: 
* commit 7ba22345337b47ca2eafaa5b679fc67b47b746e2 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Wed Aug 26 08:05:52 2026 +0200 
* Bumpat version. 
* commit c6af6622ac9ed2241fd03c31c6149cd34c28bd64 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Mon Aug 24 12:52:27 2026 +0200 
* Bytt namn på klasser pga GraphQL namnkonflikt med enum:ar. 

[cbc47](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/cbc4717d70d5b39) Sture Karlsson *2026-08-26 06:12:29*

**Pull request #76: feature: Added field to Utforare**

* Merge in RDL/mimer-datamodels from feature/DST-376-spara-klassificeringar-for-utforare-i-fritidskortets-register to develop 
* Squashed commit of the following: 
* commit 1715a02b2f394c26134f1a27dbc88b7a15d706d2 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Aug 14 14:48:47 2026 +0200 
* feature: Added field to Utforare 

[a14eb](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/a14eb3409f6670f) Riki Rhen *2026-08-17 06:34:41*

**Pull request #74: DST-341 making formansarendeId nullable, as needed in some cases by BSP**

* Merge in RDL/mimer-datamodels from feature/DST-341-formansarendeId-nullable to develop 
* Squashed commit of the following: 
* commit f48e067797f9d8e414fb321a649b9c2435922d48 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Aug 4 13:21:41 2026 +0200 
* smallfix 
* commit 94d88dd0143d99d9bd26b73a5f184d8006b8f66e 
* Author: Fröberg Sebastian (66143609) &lt;sebastian.froberg@forsakringskassan.se&gt; 
* Date:   Tue Aug 4 13:19:47 2026 +0200 
* DST-341 making formansarendeId nullable, as needed in some cases by BSP 

[070cc](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/070cc692bf65a85) Sebastian Fröberg *2026-08-04 12:56:33*

**Pull request #73: Feature/DST-326 uppdatera berakningsgrund**

* Merge in RDL/mimer-datamodels from feature/DST-326-uppdatera-berakningsgrund to develop 
* Squashed commit of the following: 
* commit e9b3914ff70d4d83f534f38707cf82f76f7ecb99 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jul 9 13:49:29 2026 +0200 
* feature: Ignore new YrkandeExempelJSON files of all types. Build locally for a new generation. 
* commit 3cbf5176b7b8f26f06c2d2cfe281ef35902c8790 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jul 9 13:44:49 2026 +0200 
* feature: Cleanup in Ersattning/Berakningsgrund. 

[0aef7](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/0aef7e6d2716586) Riki Rhen *2026-07-10 06:24:52*

**Pull request #72: feature/DST-318-skriv-om-topojo-metoden-i-codec**

* Merge in RDL/mimer-datamodels from feature/DST-318-skriv-om-topojo-metoden-i-codec to develop 
* Squashed commit of the following: 
* commit 4fadf5b11ef7d1dbeba10fe08450056bec7fd832 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Jul 6 11:28:08 2026 +0200 
* toPojo returns generic instead of object 

[1ae0c](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/1ae0c1dbd0bebba) Jack Florberg *2026-07-06 09:36:51*

**Pull request #70: Feature/DST-235 fix loading of example json**

* Merge in RDL/mimer-datamodels from feature/DST-235-fix-loading-of-example-json to develop 
* Squashed commit of the following: 
* commit 7a465445dbbe14977c00ed6081dc17ae05909ca7 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Jul 1 14:31:57 2026 +0200 
* Add extra test 
* commit 641ab7c6fe2b76271db59204248653a87d3c7a0d 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Jul 1 12:38:38 2026 +0200 
* Update README.md 
* commit 0ccac3d692f277b9502bf8fc3597fbfbb60416f9 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Jul 1 12:34:29 2026 +0200 
* Generate YrkandeExempelJSONLDWithContext.json. Moved test into separate packages. Add tests for loading resource files. 
* commit 01c7274349afc33013c8b4dd0a6aabf901186b7a 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed Jul 1 12:17:23 2026 +0200 
* Move example files to /resource. Add helper methods for loading the files as Strings 

[eedb3](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/eedb38dbacb6a33) Jack Florberg *2026-07-01 12:43:15*

**Pull request #69: Feature/DST-66 bryta ut fixtures**

* Merge in RDL/mimer-datamodels from feature/DST-66-bryta-ut-fixtures to develop 
* Squashed commit of the following: 
* commit 50ac7d308ebe9d0cbfac638b78ec2c152d08e2e2 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Jun 30 16:38:30 2026 +0200 
* Removed unused test 
* commit e2f9360ad56fc87dde06ccc5929fb9a07f605241 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Jun 30 16:30:39 2026 +0200 
* Add test that generates json-ld file 
* commit ba61bac095f2e5c84843b933d9dacdc8969305da 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Jun 30 16:27:12 2026 +0200 
* Move fixture-classes and tests to module &#x60;test-fixtures-v1&#x60; 
* commit 1a8cad33d46cc360ed191971b7c3c87ffb9c520e 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Jun 30 13:58:27 2026 +0200 
* feat: Create new module for fixtures 

[3b3ba](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/3b3bad67b38f115) Jack Florberg *2026-07-01 09:42:02*

**Pull request #68: Feature/DST-306 models uppdatera stallningstagandetyper**

* Merge in RDL/mimer-datamodels from feature/DST-306-models-uppdatera-stallningstagandetyper to develop 
* Squashed commit of the following: 
* commit 9ea5cad4f2c3c48c3d03bba843e2be2378bb5358 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Jun 29 14:12:44 2026 +0200 
* Modify Stallningstagandetyper. Remove Stallningstagandetyp.java. Register i Codec. 
* commit e4a50b7f9703d07a580d7135154086705fcab45a 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Jun 29 13:40:28 2026 +0200 
* Bump version 

[2d130](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/2d130fc5c8f72b7) Jack Florberg *2026-06-29 13:28:05*

**Pull request #67: Feature/DST-250 undersok saknar labels for enum noderna i grafen**

* Merge in RDL/mimer-datamodels from feature/DST-250-undersok-saknar-labels-for-enum-noderna-i-grafen to develop 
* Squashed commit of the following: 
* commit 57f745321308e0912d51c6d6b379351860544014 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 15:07:35 2026 +0200 
* Update CHANGELOG.md 
* commit a1c88f5e00f83518e7379e1de0ccb35544a875a2 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 11:18:38 2026 +0200 
* Change list to set to ensure uniqueness. Add some missing classes to registry 
* commit 4dceb82b630eb64d43c5435b8d25d1f48996401e 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 11:08:05 2026 +0200 
* Simplify implementation of CodecRegistries by generating the hash-maps from a list of classes instead 
* commit cdd5413e2534855195113eb6de7bae6fd1ce98fb 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 11:07:14 2026 +0200 
* Add &#x60;getRegisteredClasses()&#x60; to VariantRegistry 
* commit 7ab95b1b73c2d0c872dac9f223621e6c4b2958f4 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 10:46:27 2026 +0200 
* Add tests for CodecRegistries 
* commit b18eceb7b5be816f2129f3b54384360348b739a9 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 10:46:13 2026 +0200 
* Bump version 
* commit c4af7b12549eac1a165748b85d201df0b91eb11f 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Jun 26 09:31:10 2026 +0200 
* Allow &#x27;type&#x27; to be resolved from enums 

[5d4ac](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/5d4ac83ee9464a1) Jack Florberg *2026-06-29 08:40:02*

**Pull request #66: feature/DST-60-codec-fixa-faltkollision-i-nodetraverser**

* Merge in RDL/mimer-datamodels from feature/DST-60-codec-fixa-faltkollision-i-nodetraverser to develop 
* Squashed commit of the following: 
* commit 72a7f0c41128708d9be24407239b82c07a395010 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Thu Jun 25 14:58:18 2026 +0200 
* Removed debug log 
* commit cabee4a8fe2213e09e317a0832361fbf1148b970 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Thu Jun 25 12:56:35 2026 +0200 
* Fix problem with decoding classes with the same field names. Add tests to make sure it won&#x27;t happen again. 

[ec983](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/ec983424e69459a) Jack Florberg *2026-06-25 14:05:58*

**Pull request #65: fix: many bugs**

* Merge in RDL/mimer-datamodels from feature/DST-283-datamodell-buggar to develop 
* Squashed commit of the following: 
* commit 6e85cf85469dde86ce4e5eab4394534988685aad 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 24 14:01:46 2026 +0200 
* feature: Scope creep (: dont worry about it 
* commit 6a721a0fd0dc13ddd7a74248c9b2d0bf223a3731 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 24 13:03:59 2026 +0200 
* fix: version and changelog 
* commit cbd35f5b0c33532af1ccd17a216d8d6be908168a 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 24 12:59:11 2026 +0200 
* fix: many bugs 

[bfaa2](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/bfaa2e1f97ba9c3) Riki Rhen *2026-06-24 12:32:13*

**Pull request #64: fix: typos, bumped version, updated changelog**

* Merge in RDL/mimer-datamodels from feature/DST-276-felstaving-i-datamodels-enum to develop 
* Squashed commit of the following: 
* commit ec58353e547b2dc2bccbb77719c855d0f03595cf 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 24 08:02:58 2026 +0200 
* fix: typos, bumped version, updated changelog 

[b1a69](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/b1a694e36ca6f59) Riki Rhen *2026-06-24 06:32:24*

**Pull request #63: Feature/DST-265 lagg till berakningsgrund i codecregistry**

* Merge in RDL/mimer-datamodels from feature/DST-265-lagg-till-berakningsgrund-i-codecregistry to develop 
* Squashed commit of the following: 
* commit b97bb84160efad27dbd5da55c0e94a3a10821f81 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Jun 23 09:59:32 2026 +0200 
* fix: maybe not 
* commit 5287631652c1adc0eb3660d85dc68510b986d2a1 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Jun 23 09:52:54 2026 +0200 
* fix: maybe? 
* commit a266419ed4e17b177eefaf4b7c9b564171f38986 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 22 10:36:29 2026 +0200 
* Feature: version and changelog 
* commit 853fe2c9f41bc75451d6667ccb2b3e6ca8ad877b 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 22 10:34:29 2026 +0200 
* Feature: Add Berakningsgrund in CodecRegistries 

[9259a](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/9259a6a6293bd5b) Riki Rhen *2026-06-23 09:26:03*

**Pull request #62: Hotfix: dra om Organisations referenser.**

* Merge in RDL/mimer-datamodels from feature/DST-246-hotfix-datamodeller-organisation-organisationstyper to develop 
* Squashed commit of the following: 
* commit eb8d57db5fe262507914fdd10f86a621ce1fba3e 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 18 10:03:46 2026 +0200 
* Hotfix: dra om Organisations referenser. 

[72048](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/720489e7e000749) Riki Rhen *2026-06-18 08:10:52*

**Pull request #61: Feature/DST-191 intern referensdatahantering**

* Merge in RDL/mimer-datamodels from feature/DST-191-intern-referensdatahantering to develop 
* Squashed commit of the following: 
* commit eb7af52dbd2a7f66d2606e55d09a42f4bc0e9745 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 14:33:48 2026 +0200 
* Feature: Sakfragetyper now all point to an Ingangstyp and Produkttyp 
* commit ae1e34e0e4d7e1fc58d00db2682e71d6b87c3141 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 13:35:08 2026 +0200 
* Feature: update IRI 
* commit 585984e8ab0052715b1772b31d0d84368d74d037 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 13:33:35 2026 +0200 
* Feature: updated referenceenums 
* commit d3ffeeb231bb1a0e49e4a66d0e407bc2a6b7102f 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 12:59:40 2026 +0200 
* fix: old variablenames 
* commit ba6046ad6ccf152386fe2697abbb197a0bffb5fc 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 12:56:47 2026 +0200 
* fix: typos 
* commit 86226d0a144ad4b6688bd4f88fdc082bc7fa74b3 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 15 12:46:21 2026 +0200 
* feature: update... stuff 
* commit 270e1f67a374e1bc64423b995c076b033464569e 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 11 15:46:44 2026 +0200 
* fix: no reason to search based on kod 
* commit 793488d9ce76962183d395a053f2bc8d167252f0 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 11 15:23:50 2026 +0200 
* feature: Formated and updated reference data enums 

[68b3e](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/68b3ed04912f0bb) Riki Rhen *2026-06-15 13:14:07*

**Pull request #60: feature: changes according to user-story**

* Merge in RDL/mimer-datamodels from feature/DST-189-som-en-utvecklare-for-bsp-ska-jag-kunna-representera-en-betalsparr-i-mimer to develop 
* Squashed commit of the following: 
* commit af9cad8bbb959f3f2615cae97c68e255f49a25cb 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 15:14:20 2026 +0200 
* fix: version bump 
* commit 2255c11c535af7a0b9ae286d5b4ffe28ddea3821 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 15:11:17 2026 +0200 
* feature: changes according to user-story 

[9dd92](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/9dd92cc0c7f770b) Riki Rhen *2026-06-10 13:34:32*

**Pull request #59: Feature/KOAN-9959 samlad testdata for mimer**

* Merge in RDL/mimer-datamodels from feature/KOAN-9959-samlad-testdata-for-mimer to develop 
* Squashed commit of the following: 
* commit faabf89067c6953d22537a2463ea88c13d22bd14 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 14:08:44 2026 +0200 
* fix: post merge conflict, finally builds. 
* commit 71fb9ab1fade7e4fff7c06df35b9bd6a4b589c25 
* Merge: d18a9cb ac6651d 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 11:35:20 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9959-samlad-testdata-for-mimer 
* # Conflicts: 
* #	CHANGELOG.md 
* #	codec-v1/src/main/java/se/fk/mimer/codec/jackson/CodecJacksonModule.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/jackson/polymorphism/JsonLdDeserializerModifier.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/jackson/polymorphism/VariantInjectingSerializerModifier.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/validation/ContractValidationException.java 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/Anvandare.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/ErbjudnaDatamangdsgrupper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/Team.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/behorighet/Behorighetsroll.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/behorighet/Behorighetsroller.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/BidragssparrFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/HandlaggningFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/PersonFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/HandlaggningsIDTyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/inkomst/Inkomst.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/inkomst/anstallning/AvtaladLoneforman.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/inkomst/anstallning/AvtaladLoneformanstyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/regel/Lagrum.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/sakfragastallningstagande/sakfragaihandlaggningen/somgerrattentill/ersattning/Ersattning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/beslut/Beslut.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/beslut/Beslutsrad.java 
* commit d18a9cbd42e8b4bfc860748cd0d461cad6e42102 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 11:23:42 2026 +0200 
* feature: update README fixtures-section 
* commit 26e9ab028eb547bc0ca4d592e354faf13ca70b50 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 11:20:09 2026 +0200 
* feature: changelog and version bump 
* commit 0100e46f0ba9662eed6621d89965856b0bc5a376 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 11:17:58 2026 +0200 
* feature: tests now create YrkandeExempelJSON.json file 
* commit 6860c53dac9711cb499022f0b1329d77f56e42aa 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 10 10:51:08 2026 +0200 
* feature: Fixtures with global datatree 
* commit 10d74f9ba77b57caab84b44df072574cb69cc285 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 14:30:24 2026 +0200 
* Pull request #58: Feature/KOAN-9959 testdata doman yrkande 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testdata-doman-yrkande to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 05cf579f0f32e6127618dcf6cd9bf50c662893f7 
* Merge: 9b3a591 27cb33b 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 14:02:32 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testdata-doman-yrkande 
* commit 9b3a591d16f8738c1a949f5d95f12f6617617f61 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 13:29:32 2026 +0200 
* fix: Optional return misnamed 
* commit 8c37ed46d61bea86f1d49ad13172b9ae7d3e0927 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 11:32:13 2026 +0200 
* feature: Fixtures and tests updated and added for domain Yrkande 
* commit 30f4aae6532970bf40f1a5e6c027943f1a9aaa91 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 09:07:43 2026 +0200 
* fix: conflict 
* commit 7c7c7699914319f07b4860562c29a13c32a6e5c4 
* Merge: dabaf3d 1b4e8dc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 09:02:54 2026 +0200 
* Merge remote-tracking branch &#x27;origin/feature/KOAN-9959-testdata-doman-handlaggning&#x27; into feature/KOAN-9959-testdata-doman-yrkande 
* # Conflicts: 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/BidragssparrFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/ErsattningFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/RattenTillPeriodFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/SjukpenninggrundandeInkomstFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenBosattningOchEllerArbeteISverigeFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenInkomstFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenKostnadFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/regel/RegelValidationTest.java 
* commit 1b4e8dc3b4b59e2c6262e778e867fd3c66875042 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 16:02:33 2026 +0200 
* feature: mark warned fields as transient for pipeline build 
* commit c0e7ea493f5007e0bf822c3b870c71cda12d0ecc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 15:48:28 2026 +0200 
* feature: New and updated Fixtures for domain Uppgift. Added and updated tests. 
* commit 9ae3e4c53cd75ab92da5adfd864446c735d064cb 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:54:17 2026 +0200 
* feature: ErsattningTest tests for Berakningsgrund ownership 
* commit 477617c4e3a48bad7ee836b45ed177ca96b379ed 
* Merge: 1e9ad04 62fabf9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:36:24 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testadata-doman-sakfragastallningstagande 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/fixtures/IngangFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/sakfragetyp/SakfragetypValidationTest.java 
* commit 1e9ad040e3784dbffa959fbaba91aed45053489b 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:32:09 2026 +0200 
* feature: Added ,updated and put in tests for Fixtures in SakfragaStallningstagande domain 
* commit 33c52dccdf1bde2c113f334fe1519390df440846 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 11:01:22 2026 +0200 
* feature: StallningstagandeIHandlaggning Fixtures and tests 
* commit f9a0b2c3ddda6baec124822ba6a34e47dd78f4c6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:48:10 2026 +0200 
* feature: Shelving Fixtures and tests 
* commit 9127e90d5c36f96526f8d5c747dce969c31e8d84 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:28:16 2026 +0200 
* feature: Adjust fixtures that use IDTyp, update PersontypClassesValidationTest to test de/serialization 
* commit ca387d3a3153a5a015e14ce815a5a71a2299cd1c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:26:50 2026 +0200 
* feature: Break out IDTyp to its own Fixture 
* commit 6c7c96d3aa73c69086b893fb18cd606d829c7142 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 13:32:06 2026 +0200 
* feature: Lagrum fixtures and tests 
* commit cd7932fe7443afd0d1bfe6fca535c8f0e1164985 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:43:59 2026 +0200 
* feature: Tjanstgoring fixtures and tests 
* commit 78f363482ff29d12f810dcbfd43ff91dc7891631 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:11:43 2026 +0200 
* feature: Organisations fixtures and tests 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* ... and 1 more commit 
* commit 27cb33b0ca46340e96fc126ac5fdeb458297d85e 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 14:01:20 2026 +0200 
* Pull request #57: Feature/KOAN-9959 testdata doman handlaggning 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testdata-doman-handlaggning to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit f66c08bf5eff72b7d443bee879b6f3411d1988b1 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 13:45:36 2026 +0200 
* fix: builds 
* commit 86e80325af80a1a8e19e4d7e9736da0a8222dfcb 
* Merge: 1b4e8dc dabaf3d 
* Author: Riki Rhen (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 13:43:54 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testdata-doman-handlaggning 
* # Conflicts: 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/BidragssparrFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/ErsattningFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/RattenTillPeriodFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/sakfragaihandlaggningen/SjukpenninggrundandeInkomstFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenBosattningOchEllerArbeteISverigeFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenInkomstFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenKostnadFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/stallningstagandeihandlaggningen/StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/regel/RegelValidationTest.java 
* commit 1b4e8dc3b4b59e2c6262e778e867fd3c66875042 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 16:02:33 2026 +0200 
* feature: mark warned fields as transient for pipeline build 
* commit c0e7ea493f5007e0bf822c3b870c71cda12d0ecc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 15:48:28 2026 +0200 
* feature: New and updated Fixtures for domain Uppgift. Added and updated tests. 
* commit 9ae3e4c53cd75ab92da5adfd864446c735d064cb 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:54:17 2026 +0200 
* feature: ErsattningTest tests for Berakningsgrund ownership 
* commit 477617c4e3a48bad7ee836b45ed177ca96b379ed 
* Merge: 1e9ad04 62fabf9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:36:24 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testadata-doman-sakfragastallningstagande 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/fixtures/IngangFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/sakfragetyp/SakfragetypValidationTest.java 
* commit 1e9ad040e3784dbffa959fbaba91aed45053489b 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:32:09 2026 +0200 
* feature: Added ,updated and put in tests for Fixtures in SakfragaStallningstagande domain 
* commit 33c52dccdf1bde2c113f334fe1519390df440846 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 11:01:22 2026 +0200 
* feature: StallningstagandeIHandlaggning Fixtures and tests 
* commit f9a0b2c3ddda6baec124822ba6a34e47dd78f4c6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:48:10 2026 +0200 
* feature: Shelving Fixtures and tests 
* commit 9127e90d5c36f96526f8d5c747dce969c31e8d84 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:28:16 2026 +0200 
* feature: Adjust fixtures that use IDTyp, update PersontypClassesValidationTest to test de/serialization 
* commit ca387d3a3153a5a015e14ce815a5a71a2299cd1c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:26:50 2026 +0200 
* feature: Break out IDTyp to its own Fixture 
* commit 6c7c96d3aa73c69086b893fb18cd606d829c7142 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 13:32:06 2026 +0200 
* feature: Lagrum fixtures and tests 
* commit cd7932fe7443afd0d1bfe6fca535c8f0e1164985 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:43:59 2026 +0200 
* feature: Tjanstgoring fixtures and tests 
* commit 78f363482ff29d12f810dcbfd43ff91dc7891631 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:11:43 2026 +0200 
* feature: Organisations fixtures and tests 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* commit b9d02047de8ecd2f1994cb2cf5439585164f44be 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:09:15 2026 +0200 
* feature: Fixtures and tests for Domain grön 
* commit dabaf3dfd204c8322c8c8073812b40cb0e0c8cbb 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 08:55:30 2026 +0200 
* Pull request #55: Feature/KOAN-9959 testadata doman sakfragastallningstagande 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testadata-doman-sakfragastallningstagande to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 9ae3e4c53cd75ab92da5adfd864446c735d064cb 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:54:17 2026 +0200 
* feature: ErsattningTest tests for Berakningsgrund ownership 
* commit 477617c4e3a48bad7ee836b45ed177ca96b379ed 
* Merge: 1e9ad04 62fabf9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:36:24 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testadata-doman-sakfragastallningstagande 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/fixtures/IngangFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/sakfragetyp/SakfragetypValidationTest.java 
* commit 1e9ad040e3784dbffa959fbaba91aed45053489b 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:32:09 2026 +0200 
* feature: Added ,updated and put in tests for Fixtures in SakfragaStallningstagande domain 
* commit 33c52dccdf1bde2c113f334fe1519390df440846 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 11:01:22 2026 +0200 
* feature: StallningstagandeIHandlaggning Fixtures and tests 
* commit f9a0b2c3ddda6baec124822ba6a34e47dd78f4c6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:48:10 2026 +0200 
* feature: Shelving Fixtures and tests 
* commit 9127e90d5c36f96526f8d5c747dce969c31e8d84 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:28:16 2026 +0200 
* feature: Adjust fixtures that use IDTyp, update PersontypClassesValidationTest to test de/serialization 
* commit ca387d3a3153a5a015e14ce815a5a71a2299cd1c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:26:50 2026 +0200 
* feature: Break out IDTyp to its own Fixture 
* commit 6c7c96d3aa73c69086b893fb18cd606d829c7142 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 13:32:06 2026 +0200 
* feature: Lagrum fixtures and tests 
* commit cd7932fe7443afd0d1bfe6fca535c8f0e1164985 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:43:59 2026 +0200 
* feature: Tjanstgoring fixtures and tests 
* commit 78f363482ff29d12f810dcbfd43ff91dc7891631 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:11:43 2026 +0200 
* feature: Organisations fixtures and tests 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* commit b9d02047de8ecd2f1994cb2cf5439585164f44be 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:09:15 2026 +0200 
* feature: Fixtures and tests for Domain grön 
* commit 62fabf919ff56cc4c40dca23f4642ddd456ce08f 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 13:03:26 2026 +0200 
* Pull request #54: Feature/KOAN-9959 testadata doman ljusgul 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testadata-doman-ljusgul to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 36287f1eef33513e8073cbebe570322b464ff442 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 08:24:52 2026 +0200 
* fix: Update some references in CodecRegistries 
* commit c687d06c19e42735e3b1dbb1b068a9d128b46ef2 
* Merge: 9127e90 cebc27e 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:53:23 2026 +0200 
* Merge branch &#x27;feature/KOAN-9959-samlad-testdata-for-mimer&#x27; into feature/KOAN-9959-testadata-doman-ljusgul 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/fixtures/IngangFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/PersonFixtures.java 
* commit 9127e90d5c36f96526f8d5c747dce969c31e8d84 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:28:16 2026 +0200 
* feature: Adjust fixtures that use IDTyp, update PersontypClassesValidationTest to test de/serialization 
* commit ca387d3a3153a5a015e14ce815a5a71a2299cd1c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 14:26:50 2026 +0200 
* feature: Break out IDTyp to its own Fixture 
* commit 6c7c96d3aa73c69086b893fb18cd606d829c7142 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 13:32:06 2026 +0200 
* feature: Lagrum fixtures and tests 
* commit cd7932fe7443afd0d1bfe6fca535c8f0e1164985 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:43:59 2026 +0200 
* feature: Tjanstgoring fixtures and tests 
* commit 78f363482ff29d12f810dcbfd43ff91dc7891631 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:11:43 2026 +0200 
* feature: Organisations fixtures and tests 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* commit b9d02047de8ecd2f1994cb2cf5439585164f44be 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:09:15 2026 +0200 
* feature: Fixtures and tests for Domain grön 
* commit cebc27ec8d25e9ef9d101aeb6d967fb5e2fc639b 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:46:07 2026 +0200 
* Pull request #53: Feature/KOAN-9959 testdata doman bla 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testdata-doman-bla to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 6c7c96d3aa73c69086b893fb18cd606d829c7142 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 13:32:06 2026 +0200 
* feature: Lagrum fixtures and tests 
* commit cd7932fe7443afd0d1bfe6fca535c8f0e1164985 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:43:59 2026 +0200 
* feature: Tjanstgoring fixtures and tests 
* commit 78f363482ff29d12f810dcbfd43ff91dc7891631 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 10:11:43 2026 +0200 
* feature: Organisations fixtures and tests 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* commit b9d02047de8ecd2f1994cb2cf5439585164f44be 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:09:15 2026 +0200 
* feature: Fixtures and tests for Domain grön 
* commit 7c7a3ab1b32d4473f92dcc60c7cca89f51c23903 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Jun 4 12:43:20 2026 +0200 
* Pull request #52: Feature/KOAN-9959 testdata doman gron 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testdata-doman-gron to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 67367913d21f43949909a6f037aaa9f59ebc3f98 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:55:47 2026 +0200 
* fix: actually builds 
* commit b152657c16108e4b692770b78cae1761768a9a67 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:46:39 2026 +0200 
* fix: Inkomst tests and subclasses fixed 
* commit a6b3c575a3e091b8fe9811191e456ccb355c2790 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:22:53 2026 +0200 
* fix: clear out some completely useless assertEquals checks 
* commit b9d02047de8ecd2f1994cb2cf5439585164f44be 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Jun 3 09:09:15 2026 +0200 
* feature: Fixtures and tests for Domain grön 
* commit 00b038f3a611e0746a6a99bfc3ad76ae6e2e0603 
* Author: Riki Rhen &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Jun 2 14:04:27 2026 +0200 
* Pull request #51: Feature/KOAN-9959 testdata doman senapsgul 
* Merge in RDL/mimer-datamodels from feature/KOAN-9959-testdata-doman-senapsgul to feature/KOAN-9959-samlad-testdata-for-mimer 
* Squashed commit of the following: 
* commit 4cf8fb2a4c2875d1cc7d5d8b3ca637e1857def4f 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 15:32:23 2026 +0200 
* feature: Anstallning fixtures and tests 
* commit 1027b8f41e82b3ae1319c2f06f3e62098464f2d6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 15:13:47 2026 +0200 
* fix: renaming according to convention 
* commit 5974127b9ac6351b28eebc628addd8346c7692d6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 15:10:53 2026 +0200 
* feature: Inkomst Fixtures and tests 
* commit 95a758a9782702e97a391a80ede2298903b68a6e 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 13:05:33 2026 +0200 
* feature: Changelog 
* commit ee4ba65fc7a0c236545ce07db0aa6fd5292e3423 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 12:45:23 2026 +0200 
* feature: Fixtures for domain Gray 

[b8f99](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/b8f99e8da474fd8) Riki Rhen *2026-06-10 12:33:24*

**Pull request #56: feature/KOAN-8599-livscykelhantering-uppgradera-java-version-till-21**

* Merge in RDL/mimer-datamodels from feature/KOAN-8599-livscykelhantering-uppgradera-java-version-till-21 to develop 
* Squashed commit of the following: 
* commit 356c9b04d6e98e12b6bb1911c3d30b5c159c5b80 
* Author: Marcus Sundbom &lt;marcus.sundbom@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 13:26:16 2026 +0200 
* Tagit bort overflödiga beroenden. 
* commit f8a961f9d8b51cb0d66de862e76aae3fcecd110d 
* Author: Marcus Sundbom &lt;marcus.sundbom@forsakringskassan.se&gt; 
* Date:   Mon Jun 8 11:55:40 2026 +0200 
* Tagit bort overflödiga beroenden. 
* commit d62ab9c1f6c0165c868be9a7422bc7faec18db7f 
* Author: Marcus Sundbom &lt;marcus.sundbom@forsakringskassan.se&gt; 
* Date:   Fri Jun 5 14:41:44 2026 +0200 
* Java 21 uppgradering 

[ac665](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/ac6651de8722f9f) Marcus Sundbom *2026-06-09 08:57:02*

**Pull request #50: Feature/KOAN-9773**

* Merge in RDL/mimer-datamodels from feature/KOAN-9773 to develop 
* Squashed commit of the following: 
* commit 091a4adf314f4e08a808bf500912595d366b1609 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 10:58:57 2026 +0200 
* Remove dependencies 
* commit 93ad757992e60ec3c8bfcab0d2725aa0a894ecbc 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 10:07:51 2026 +0200 
* Remove dependencies 
* commit 4fba24533ac8cb83bef02d06f81e44e1bee9879b 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Mon Jun 1 08:58:46 2026 +0200 
* Remove dependencies 
* commit 2b096d942976ab8a51f7d57feba2d06bc8c0de51 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Fri May 29 08:13:25 2026 +0200 
* Remove dependencies 
* commit a8b839259faa93359a3eb1c8480b0c5a0f8385c5 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Thu May 28 23:13:49 2026 +0200 
* Remove dependencies 
* commit 50ef1ee468f09252e0ce6e36fabcc2902c393b82 
* Merge: 5351392 3d967e2 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Thu May 28 23:10:13 2026 +0200 
* Merge branch &#x27;develop&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/KOAN-9773 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/jackson/DataleveransJacksonTest.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/Berakningsgrunder.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/Periodisering.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/Verksamhetslogiktyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/Anvandare.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/ErbjudnaDatamangder.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/behorighet/Behorighetsgrupper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/anvandare/behorighet/Behorighetsroll.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/fixtures/OrganisationsFixtures.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/Handlaggning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/Handlaggningsspecifikation.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/Informationsobjekt.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/Uppgift.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/Uppgiftsdata.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/Uppgiftsspecifikation.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/processbeskrivning/AbstraktProcessbeskrivning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/processbeskrivning/Aktivitet.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/handlaggning/uppgift/regelutfall/Regelutfallstyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/inkomst/anstallning/AvtaladLoneformanstyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/person/FysiskPerson.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/produkt/Produkt.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/produkt/ingang/Ingang.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/regel/Lagrum.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/regel/ParagrafArtikel.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/regel/Punkt.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/regel/Stycke.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/sakfragastallningstagande/sakfragaihandlaggningen/somgerrattentill/ersattning/Berakningsgrund.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/tjanstgoringitotalforsvaret/PlikttypForTjanstgoringITotalforsvaret.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/tjanstgoringitotalforsvaret/TjanstgoringITotalforsvaretTyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/Formanstyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/erbjudande/Erbjudandetyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/sakfraga/Sakfraga.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/sakfraga/Sakfragetyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/handlaggning/uppgift/Regelutfall.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfragaihandlaggningen/SakfragaIHandlaggningen.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfragaihandlaggningen/medanknytningtillformaner/bidragssparr/bidragssparr/Bidragssparr.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfragaihandlaggningen/somgerrattentill/Beloppstyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfragaihandlaggningen/somgerrattentill/ersattning/Ersattning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/Yrkande.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/beslut/Beslut.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/yrkande/beslut/Beslutsrad.java 
* commit 5351392c98413def16acf6180ca589867c04a6cf 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Thu May 28 13:12:02 2026 +0200 
* Remove dependencies 
* commit 89bdaccb8b9e79d222ed7af16d319bda5d22f9d3 
* Merge: 18fd660 71bfdea 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Thu May 28 10:11:07 2026 +0200 
* Merge remote-tracking branch &#x27;origin/develop&#x27; into feature/KOAN-9773 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/fixtures/YrkandeFixtures.java 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/Forman.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/handlaggning/uppgift/Uppgiftsspecifikation.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/organisation/OrganisationsIdentitet.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/FysiskPerson.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/Persontyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/adress/Adress.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/adress/Folkbokforingsadress.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/SakfragaStallningstagande.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/SakfragaIHandlaggningen.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfragaihandlaggningen/medanknytningtillformaner/bidragssparr/bidragssparr/Bidragssparr.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/stallningstaganden/StallningstagandeIHandlaggningen.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/Yrkande.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/beslut/Beslut.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/roller/RollIResultatet.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/roller/RollIYrkande.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/roller/Yrkanderoll.java 
* commit 18fd6609e1f651123bc3b3d13bc3d2f748d03a1d 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Wed May 27 17:34:38 2026 +0200 
* Remove dependencies 
* commit 59020b74d2ae046daca58d6c6b2d10641ae839aa 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:55:22 2026 +0200 
* Remove dependencies 
* commit 3ec6cc944f7d5ef5be13f77cb99673f27d638b81 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:52:45 2026 +0200 
* Remove dependencies 
* commit 153b8518f020d107d9bc5186ed12bff7c235fad8 
* Author: Malmquist Jim (66143507) &lt;jim.malmquist@forsakringskassan.se&gt; 
* Date:   Wed May 27 08:35:31 2026 +0200 
* Remove dependencies 

[558c0](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/558c0a6348ebfa0) Jim Malmquist *2026-06-02 06:22:37*

**Pull request #49: Feature/KOAN-10031 uppdatera datamodellerna 3 electric bogaloo second coming**

* Merge in RDL/mimer-datamodels from feature/KOAN-10031-uppdatera-datamodellerna-3-electric-bogaloo-second-coming to develop 
* Squashed commit of the following: 
* commit 351bcee409c19c2702edba62379eb75a535f8b67 
* Merge: 1f6199d badeac0 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 28 09:34:41 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-10031-uppdatera-datamodellerna-3-electric-bogaloo-second-coming 
* # Conflicts: 
* #	gradle.properties 
* commit 1f6199d55730291b1ee07af05c74fe7e6475bc52 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 28 08:47:24 2026 +0200 
* fix: Missed some new objects in CodecRegistries 
* commit 40b84277045206ef1756a47ed76953f3480265b9 
* Merge: d99e97e 71bfdea 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:37:52 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-10031-uppdatera-datamodellerna-3-electric-bogaloo-second-coming 
* commit d99e97e5aa2cd0e47daad81f8d6c3482e2124128 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:16:12 2026 +0200 
* fix: typotypo 
* commit 3626ec84a6ebfb05444a6950de1065854f8a7fcd 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:12:39 2026 +0200 
* fix: she build 
* commit e9e5a6c1f09e356154f563abd5e992f21abd1afc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 16:06:03 2026 +0200 
* fix: typo 
* commit 05dbe21ac12758e897d9227e6674bada633fea35 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:54:15 2026 +0200 
* fix: remove placeholder Bsptyper, fix addBeslutsrad in Beslut. 
* commit 724693fd038d5147a0e45530a052d0b48989384e 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:51:41 2026 +0200 
* fix: remove unnecessary &quot;v1&quot; package in Codec-v1 and Models-v1 modules 
* commit 33446fa8afc2df141dee5a2862c395fc8b39f8e9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:46:37 2026 +0200 
* fix: local collection in Beslutsrad changed to List. Now returns copyOf. 
* commit 97caf5c500acba6afb07d6396bcda61ec8701ac4 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:41:58 2026 +0200 
* fix: break apart kostnader för läkarvård/sjukvård i sverige to two different enums 
* commit 5e14a0d9e6b2347c568f34ed2912be172cda1e6f 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:17:10 2026 +0200 
* fix: cleanup 
* commit 4033baa67cacb731d6e49887a4aa804c8a485960 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 15:15:45 2026 +0200 
* feature: relevanta referensdataobjekt uppdaterade med IRI, version, namn och kod 
* commit 81a289712fafceace1a37303ed25760622e10f48 
* Merge: 6c3107c 9e86934 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 13:08:27 2026 +0200 
* Merge branch &#x27;feature/KOAN-9762-Skapa-Referensdata-enums&#x27; into feature/KOAN-10031-uppdatera-datamodellerna-3-electric-bogaloo-second-coming 
* commit 9e869344c6cad09013b75b299532cfdaa6d5de59 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Wed May 27 13:06:23 2026 +0200 
* Fler värden för Bsptyper. 
* commit bc134ad8e609538bed8d4c380e42d655fb99da89 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Wed May 27 10:31:37 2026 +0200 
* Fler värden för Bsptyper. 
* commit 6c3107c1a721a2971a1b89cf0eab5d8f9adbbc26 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 27 08:57:41 2026 +0200 
* feature: will-have-to-be-enough updates pre-PR 
* commit d0e5691d2ac9ada9aa3d19082c93eb416647229c 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Wed May 27 08:57:36 2026 +0200 
* Fler värden för Bsptyper. 
* commit 0dd595816798d98b946c35869207e5146d298292 
* Author: Karlsson Sture (66143505) &lt;sture.karlsson@forsakringskassan.se&gt; 
* Date:   Wed May 27 07:58:26 2026 +0200 
* Lagt till nytt package v1 och ny enum  Bsptyper. 
* commit c379080781f7da6fbbd86ce611f85664816ac6b4 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon May 25 15:40:11 2026 +0200 
* feature: more model updates 
* commit 5fb4e873d8c689ef8a51b22f263a64331c5e20a6 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon May 25 13:22:01 2026 +0200 
* feature: Improved BidragssparrValidationTest with more thorough testing. 
* ... and 11 more commits 

[3d967](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/3d967e22bb782a6) Riki Rhen *2026-05-28 08:08:09*

**Pull request #47: Feature/KOAN-9306 livscykelhantera beroenden sprint 9**

* Merge in RDL/mimer-datamodels from feature/KOAN-9306-livscykelhantera-beroenden-sprint-9 to develop 
* Squashed commit of the following: 
* commit 628a72a7f6795ae998bc84e8941e9b21ef9187ba 
* Merge: d3d220a 71bfdea 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Thu May 28 08:49:57 2026 +0200 
* Merge remote-tracking branch &#x27;origin/develop&#x27; into 
* feature/KOAN-9306-livscykelhantera-beroenden-sprint-9 
* commit d3d220aa2c2b15bb5dc8858e82dfdd08a309fa7e 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Mon May 25 21:11:58 2026 +0200 
* version 
* commit d874ec316ce48d7f41a204d287a6c534df707c31 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Mon May 25 10:30:41 2026 +0200 
* Updated libs 

[badea](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/badeac098a09f4c) Jonas Bissmark *2026-05-28 07:02:22*

**Pull request #48: added license**

* Merge in RDL/mimer-datamodels from feature/add-license to develop 
* Squashed commit of the following: 
* commit 9bc691963a003033e6d642339d1e5bca5cb8b03c 
* Author: Johansson Simon (66130117) &lt;simon.johansson@forsakringskassan.se&gt; 
* Date:   Wed May 27 08:34:56 2026 +0200 
* added license 

[71bfd](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/71bfdea66648829) Simon Johansson *2026-05-27 08:29:13*

**Pull request #39: bugfix: Add TypeInfo and SubType annotations to help Jackson serialize subtypes.**

* Merge in RDL/mimer-datamodels from bugfix/KOAN-9932-fixa-deserialiseringsproblem-av-vara-modeller to develop 
* Squashed commit of the following: 
* commit 39b95fa06cee69067dbc9472fa4c5e95b3ede263 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri May 22 13:50:26 2026 +0200 
* fix: reformat CHANGELOG 
* commit 30ce0823ce6a78e69572fdd3931bb338a12f7915 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri May 22 13:49:46 2026 +0200 
* fix: cleanup in Adress. Extract duplicate code in VariantInjectingDelegatingSerializer 
* commit 63bf904b5799202e52761eca47551d7ebfa8febf 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri May 22 12:25:23 2026 +0200 
* bugfix: Add TypeInfo and SubType annotations to help Jackson serialize subtypes. Add serializeWithType override method in VariantInjectingDelegatingSerializer to handle these annotations. 

[0ed11](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/0ed11058b871c93) Riki Rhen *2026-05-22 11:55:36*

**Pull request #38: feature/KOAN-10033-bugfix-ogiltligt-falt-i-handlaggning**

* Merge in RDL/mimer-datamodels from feature/KOAN-10033-bugfix-ogiltligt-falt-i-handlaggning to develop 
* Squashed commit of the following: 
* commit 21cbe4b401b2b683047372dbefc4881bd9b1085d 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Wed May 20 14:35:52 2026 +0200 
* Bump version. Modify getters 

[f2087](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/f20872af1f10819) Jack Florberg *2026-05-21 08:13:14*

**Pull request #37: hotfix: Yrkande.avserSakfragaStallningstagande back to a Collection**

* Merge in RDL/mimer-datamodels from hotfix/KOAN-10024-yrkandes-avsersakfragastallningstagande-slutade-vara-en-lista to develop 
* Squashed commit of the following: 
* commit 238106d4ab89addda44e4defc2190d17a59d79a5 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 20 08:01:23 2026 +0200 
* fix: bump version again because mistakes were made 
* commit cd6769c9a5d7131e3f58b8251e2cb41017fea704 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 19 15:55:01 2026 +0200 
* fix: remove Optional getter of @NotNull field 
* commit ed096a158a1129df57c2f37434d4c0381faf105f 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 19 15:31:20 2026 +0200 
* hotfix: Yrkande.avserSakfragaStallningstagande back to a Collection 

[72cba](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/72cba31923e1f2d) Riki Rhen *2026-05-20 06:07:22*

**Pull request #36: Feature/KOAN-9420 datamodel adjustments**

* Merge in RDL/mimer-datamodels from feature/KOAN-9420-datamodel-adjustments to develop 
* Squashed commit of the following: 
* commit 14fa9218ea91fddf07df2c0df60b32424062f0fd 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon May 18 08:48:49 2026 +0200 
* fix: PR comments 
* commit b370f6c76200a6c54ae21ac25b9bb3e0f97dd9b2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 13 09:12:18 2026 +0200 
* fix: weird non-import 
* commit 0f6f7b9f8b881668e3173175102ed45cdc566f93 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 13 09:05:29 2026 +0200 
* fix: cleanup 
* commit 609f643302efee058f12458f1303b66ec117f495 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed May 13 08:25:08 2026 +0200 
* fix: cleanup/PR comments 
* commit 2c54507b39544b6f249e52fb1865fb9ebdc16bef 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 12 14:40:21 2026 +0200 
* refactor: changes in class names to make field/class mapping without guesswork 
* commit 97e14da6b10eda86000b32651d36aa8e091967e9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 12 10:12:54 2026 +0200 
* fix: some missing ID values 
* commit 149ed3fd85a169d236dc3106061d5a9878783aec 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 12 10:09:44 2026 +0200 
* fix: cleanup 
* commit 7154a0246cca45892bfb8d21e2790cd71daab056 
* Merge: 212eaca 38be3b3 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 12 08:49:15 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9420-datamodel-adjustments 
* # Conflicts: 
* #	gradle.properties 
* commit 212eacab7cb6c11b983bc849caec08f664e8be52 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue May 12 08:08:32 2026 +0200 
* fix: version bump 
* commit a6dd538d2b97c5db8bd3366ef3d3007726162b2d 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri May 8 14:34:25 2026 +0200 
* refactor: adjust many datamodels and fixtures to be actually useful/not create circular dependencies/adjusted names/etc... 
* commit ea1c432475e8f7dac71545c8a0b010323857ca10 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 7 15:28:46 2026 +0200 
* fix: Unnecessary SuperBuilder annotation 
* commit ef846bdc371c84b9cd9e1d263813ad5d1a9f4d17 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 7 15:28:01 2026 +0200 
* fix: import updates to new package names 
* commit 2e30b73fd20b32d22419cf571e330210976fcc7b 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 7 15:25:40 2026 +0200 
* fix: Typo in name 
* commit 7fb78bd0c5129189e10ee31b28760c0cf45fd2ac 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu May 7 15:25:24 2026 +0200 
* fix: package renaming 

[2b030](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/2b0304c85fc6115) Riki Rhen *2026-05-18 08:21:16*

**Pull request #35: uppdaterat README för mimer-datamodels**

* Merge in RDL/mimer-datamodels from fix/KOAN-9801-uppdatera-readme to develop 
* Squashed commit of the following: 
* commit ef68a66334cf1c000263a3aa91ceb9e047592822 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu May 7 10:44:56 2026 +0200 
* uppdaterat README för mimer-datamodels 

[38be3](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/38be3b3795022d0) Sebastian Rydström *2026-05-07 15:21:56*

**Pull request #33: feature: toPojo method**

* Merge in RDL/mimer-datamodels from feature/KOAN-9420-to-pojo-method-in-codec to develop 
* Squashed commit of the following: 
* commit 5975fda55d82e486568d508fce69bd5c8b185917 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon May 4 09:46:43 2026 +0200 
* fix: Scopecreep is real, refactor to datamodels to get it to build. 
* commit a802dbd8890117c3e19f122de7eae3035e9e7b9e 
* Merge: bbd8201 7681016 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 30 11:50:51 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9420-to-pojo-method-in-codec 
* # Conflicts: 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/api/Codec.java 
* commit bbd820103c73a1c6d9be988096bd0e8288dc5140 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 30 11:40:06 2026 +0200 
* fix: adapt optional fields in Yrkande 
* commit b4a1e0e694b660ac63d400421971664f4988503f 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 29 15:04:09 2026 +0200 
* fix: Yrkande.rollerIYrkandet should not be Optional. 
* commit 4a79a23abddc8aa20a6b78b3b395ac645f21da1f 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 29 14:23:04 2026 +0200 
* feature: toPojo method 

[438f0](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/438f0c458b82905) Riki Rhen *2026-05-04 07:52:20*

**Pull request #29: Feature/KOAN-9586 implementera codec ens losningar for byte extraktion i klienten**

* Merge in RDL/mimer-datamodels from feature/KOAN-9586-implementera-codec-ens-losningar-for-byte-extraktion-i-klienten to develop 
* Squashed commit of the following: 
* commit 95cbab21717547ba308e38374920c90664c1199d 
* Merge: 3408b8b 87ce8e4 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 30 11:41:08 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9586-implementera-codec-ens-losningar-for-byte-extraktion-i-klienten 
* # Conflicts: 
* #	gradle.properties 
* commit 3408b8b169c336f7c4500c080af33287671e722c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 29 13:40:48 2026 +0200 
* fix: cleanup 
* commit c36f4cb92a7be39c3e23280955d2514770837852 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Apr 24 08:43:48 2026 +0200 
* fix: tiny cleanup 
* commit 1f0c28eca6b096818b50d5b778a7b5ce826816fd 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 23 15:32:42 2026 +0200 
* fix: now builds after conflict 
* commit f8ed68f7059f99ed065d69192a592c2039e80974 
* Merge: 9f65b37 50b19ce 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 23 15:24:22 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9586-implementera-codec-ens-losningar-for-byte-extraktion-i-klienten 
* # Conflicts: 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/api/MimerCodec.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/jackson/CodecJacksonModule.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/registry/CodecRegistries.java 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/fixtures/YrkandeFixtures.java 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/jackson/DataleveransJacksonTest.java 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/jackson/VariantRoundTripTest.java 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/IDTyp.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/Period.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/forman/sakfraga/Sakfraga.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/handlaggning/Handlaggning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/handlaggning/uppgift/Uppgift.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/handlaggning/uppgift/processbeskrivning/AbstraktProcessbeskrivning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/referensdata/produceratresultat/ersattning/Berakningsgrund.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/referensdata/tjanstgoringitotalforsvaret/TjanstgoringsStatustyper.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/referensdata/yrkande/Yrkanderoller.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/tjanstgoringitotalforsvaret/TjanstgoringITotalforsvaret.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/ErbjudandeFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/FormanFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/HandlaggningFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/PersonFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/SakfragaFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/handlaggning/HandlaggningValidationTest.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/validation/FysiskPersonValidatorTest.java 
* commit 9f65b3717f425b360a37f77eed0ff8af4c6c21b4 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 12:13:55 2026 +0200 
* feature: expose byte extraction method in API 
* commit 98f171ce46d63bb0374e3b4b6e7edda8dc93aafb 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 08:11:45 2026 +0200 
* fix: package typo 
* commit a4ba26717bcf0e119881b34f966b7ec91eea10dc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 14:09:24 2026 +0200 
* feature: properly categorized fixtures 
* commit 6a39219ff9d0c9ce42b6519c398b91a6b9af4a81 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:59:05 2026 +0200 
* fix: post-conflict version bump 
* commit db3d143a32bfab570dff48bc5bdad5f9fd816379 
* Merge: 9a3fe8e d8712ce 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:58:40 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen 
* # Conflicts: 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produceratresultat/bedomdinkomst/BedomdInkomst.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produceratresultat/periodtillampliglagstiftning/PeriodTillampligLagstiftning.java 
* commit 9a3fe8ee056f964a593a8cfc1186a939b5185ad2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:30:22 2026 +0200 
* fix: fixed tests, now builds 
* commit 6907d5bb48b93926c2f45ee93c455db93b8874a2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 12:43:32 2026 +0200 
* feature: Testing for relevant parts of model structure 
* commit e671f2daec90ec85dc7f73ae8606fb9b7f97e722 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 14 13:53:47 2026 +0200 
* fix: correct Beslut/Beslutrad relationship 
* commit 0fffa9acee465fd5d1d2991935247cf906c6f466 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 14 08:42:42 2026 +0200 
* feature: Rename duplicate names, add Individ 
* commit c389bf73d13e348bb7425c13a959beda85291c3e 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 15:34:24 2026 +0200 
* refactor: Delete all old and deprecated classes. Update CodecRegistries to follow new structure 
* commit 786d37f10dc9fcdc95e8913dc3c1a593eab58460 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 14:10:46 2026 +0200 
* fix: wrong import in Regel 
* commit 1bda214fbceedcefedc406d6e3f7e933b43b6f72 
* Merge: 59a9c36 a86e6cc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 14:07:07 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen 
* # Conflicts: 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/fixtures/YrkandeFixtures.java 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/jackson/DataleveransJacksonTest.java 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/lagrum/Lagrum.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/FysiskPerson.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/JuridiskPerson.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/Person.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/foretradare/Funktionar.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/person/foretradare/Ombud.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/SakfragaBedomning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/AnledningIngenBidragssparr.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/Bidragssparr.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/Bidragssparrgrund.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/GrundForBidragssparrutredning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/IngenSparrAnledning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/sakfragastallningstagande/sakfraga/Sakfraga.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/validation/FysiskPersonValidator.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/yrkande/Yrkande.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/fixtures/FormanFixtures.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/forman/FormanTest.java 
* #	models-v1/src/test/java/se/fk/mimer/datamodel/v1/validation/FysiskPersonValidatorTest.java 
* commit 59a9c3692af9ff0d4759345380b20e6c10bec86e 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 14:05:10 2026 +0200 
* feature: new Handläggning/Uppgift category 
* commit e80b28cec6f601f598bbbc74a22bbf67dd64b8da 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 09:26:55 2026 +0200 
* feature: New Yrkande category 
* commit f28e481560294e2d5182bceb56963266ad30aafc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Apr 10 11:25:36 2026 +0200 
* refactor: Produkt updated and renamed to Förmån 
* ... and 26 more commits 

[76810](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/7681016b0427848) Riki Rhen *2026-04-30 09:48:49*

**Pull request #31: feature/KOAN-9717-klienten-kan-skapa-och-skicka-metadata-pa-nya-formatet-till-slussen**

* Merge in RDL/mimer-datamodels from feature/KOAN-9717-klienten-kan-skapa-och-skicka-metadata-pa-nya-formatet-till-slussen to develop 
* Squashed commit of the following: 
* commit 501bffd6a148ff9c482ca9447fceead09a4dd173 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Apr 27 13:33:43 2026 +0200 
* Bump version. 
* commit 51e9f75797c49e04ef096c4e234e6a3ae1364f09 
* Merge: a80989a 293e200 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Apr 27 13:29:25 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9717-klienten-kan-skapa-och-skicka-metadata-pa-nya-formatet-till-slussen 
* commit a80989a014ca721f38c236cfe9e66dd3790ee01e 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Apr 24 11:05:44 2026 +0200 
* Bump version. Add new fields to Metadata object. 

[87ce8](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/87ce8e41b5a3c87) Jack Florberg *2026-04-27 11:40:38*

**Pull request #32: fix(models-v1): extension of yrkande and handlaggning now possible**

* Merge in RDL/mimer-datamodels from fix/KOAN-9839-lagg-till-superbuilder to develop 
* Squashed commit of the following: 
* commit 0d9f2efb7d6b04d1f73f7b7ef37bcd1fb67097dd 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Apr 27 10:47:20 2026 +0200 
* fix(models-v1): extension of yrkande and handlaggning now possible 

[293e2](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/293e200561072f1) Sebastian Rydström *2026-04-27 09:00:57*

**Pull request #27: Feature/KOAN-9479 implementera restrerande av nya fiff infomodellen**

* Merge in RDL/mimer-datamodels from feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen to develop 
* Squashed commit of the following: 
* commit 47f69b5a02badf7786bb99a68f96c4527f815239 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 23 15:10:13 2026 +0200 
* fix: final PR comments 
* commit 01fe5c8f3b51e5b889362a8915c0c93e6691e713 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 23 08:09:17 2026 +0200 
* fix: BAS prefix till bas roller 
* commit 08cdbba93cfa01b1b7534ec3f69306257bb1e3a5 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 23 08:08:25 2026 +0200 
* fix: typo 
* commit 5ddc193d58be0f507664ee9027ac0cb8d2f77cf0 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 22 16:06:40 2026 +0200 
* feature: Add närståendepenning &quot;Den som är sjuk&quot; role 
* commit 0cb0e4cb3307d404bdfc02d73a799cdd9a535fca 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 22 16:01:46 2026 +0200 
* fix: Add missing superclasses to CodecJacksonModule 
* commit 31603f92f1d19e70e34f59b446c9f6cd9ad917cc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 22 15:21:01 2026 +0200 
* fix: Fix so tests pass. One left 
* commit f978ce62b1d20852a328c7444675fd7bb6ae177c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 22 15:11:02 2026 +0200 
* fix: no Monstring 
* commit ec7cc74d82b675624909f26ec5b14fcb2ab20213 
* Merge: f1c3a2d 8978608 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 22 12:38:10 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen 
* # Conflicts: 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/jackson/CodecJacksonModule.java 
* #	codec-v1/src/main/java/se/fk/mimer/codec/v1/registry/CodecRegistries.java 
* #	codec-v1/src/test/java/se/fk/mimer/codec/v1/jackson/VariantRoundTripTest.java 
* #	gradle.properties 
* commit f1c3a2d9312af31ab1bddb195f88f369ff2cdade 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 21 15:23:06 2026 +0200 
* feature: add HandlaggningsIDTyp 
* commit d3b897c6e205c734a34a71b6087eb33fd4a8e3d6 
* Merge: 5546914 7acb799 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 21 15:10:40 2026 +0200 
* Merge branch &#x27;refs/heads/develop&#x27; into feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen 
* # Conflicts: 
* #	gradle.properties 
* commit 55469141c009b1290835a5901881f5b84aec2e76 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 21 15:08:02 2026 +0200 
* fix: PR comments 
* commit 84abed7f73535843ce511447ba2d7333137a9f90 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 15:44:58 2026 +0200 
* fix: PR comment fixes 
* commit b303e3f659d07eaebffedd5ff703e65a2c396e59 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 12:46:25 2026 +0200 
* feature: cleanup unused referencedata + add new Sakfrågetypkategori. 
* commit 98f171ce46d63bb0374e3b4b6e7edda8dc93aafb 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 08:11:45 2026 +0200 
* fix: package typo 
* commit a4ba26717bcf0e119881b34f966b7ec91eea10dc 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 14:09:24 2026 +0200 
* feature: properly categorized fixtures 
* commit 6a39219ff9d0c9ce42b6519c398b91a6b9af4a81 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:59:05 2026 +0200 
* fix: post-conflict version bump 
* commit db3d143a32bfab570dff48bc5bdad5f9fd816379 
* Merge: 9a3fe8e d8712ce 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:58:40 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9479-implementera-restrerande-av-nya-fiff-infomodellen 
* # Conflicts: 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produceratresultat/bedomdinkomst/BedomdInkomst.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produceratresultat/periodtillampliglagstiftning/PeriodTillampligLagstiftning.java 
* commit 9a3fe8ee056f964a593a8cfc1186a939b5185ad2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 13:30:22 2026 +0200 
* fix: fixed tests, now builds 
* commit 6907d5bb48b93926c2f45ee93c455db93b8874a2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Apr 15 12:43:32 2026 +0200 
* feature: Testing for relevant parts of model structure 
* commit e671f2daec90ec85dc7f73ae8606fb9b7f97e722 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Apr 14 13:53:47 2026 +0200 
* fix: correct Beslut/Beslutrad relationship 
* ... and 33 more commits 

[50b19](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/50b19cec41aa887) Riki Rhen *2026-04-23 13:17:50*

**Pull request #30: feature(codec-v1): nytt JSON-LD format i codec**

* Merge in RDL/mimer-datamodels from feature/KOAN-9552-codec-creates-correct-JSON-LD to develop 
* Squashed commit of the following: 
* commit 48eaea301b48d565788b6f32c0c635cb73042192 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Apr 20 14:48:04 2026 +0200 
* fix(codec-v1): updated version and minor clean up 
* commit df91d2dc7d79a5410a6576cb8daaf3d931af3cf1 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Apr 20 13:32:45 2026 +0200 
* feature(codec-v1): nytt JSON-LD format i codec 

[89786](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/89786082c037133) Sebastian Rydström *2026-04-22 07:26:49*

**Pull request #28: feature/KOAN-9606-uppdatera-codec-att-validera-payloadens-data**

* Merge in RDL/mimer-datamodels from feature/KOAN-9606-uppdatera-codec-att-validera-payloadens-data to develop 
* Squashed commit of the following: 
* commit 27af53d1eb37fc682e33cad3ba9f773e58c58822 
* Author: Jack Florberg &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Thu Apr 16 07:28:44 2026 +0200 
* Bump version. Update codec &#x27;encode&#x27; method to validate the data object in EncodeRequest 

[7acb7](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/7acb79975197b3e) Jack Florberg *2026-04-20 05:32:15*

**Pull request #26: bugfix/KOAN-9608-gar-inte-att-dra-in-senaste-modellerna-i-klienten**

* Merge in RDL/mimer-datamodels from bugfix/KOAN-9608-gar-inte-att-dra-in-senaste-modellerna-i-klienten to develop 
* Squashed commit of the following: 
* commit 66045a8126b123de963f9dc6cd545819ec4813f5 
* Author: Florberg Jack (66142854) &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Mon Apr 13 10:51:57 2026 +0200 
* Bump version. Removed rdl-utils import for models-v1 module. Introduced new exception &#x27;MimerModelsException&#x27;. Change exception thrown to new exception type 

[d8712](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/d8712cea1a4c7d8) Jack Florberg *2026-04-14 10:41:12*

**Pull request #25: Fix/KOAN-9605 ta bort variant fran rawData**

* Merge in RDL/mimer-datamodels from fix/KOAN-9605-ta-bort-variant-fran-rawData to develop 
* Squashed commit of the following: 
* commit 0fbdabc5d1c185caf497dbc5418b04b2a8088fb9 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Wed Apr 8 14:14:02 2026 +0200 
* patch(codec-v1): bumped version 
* commit 2202c50a0efd525c15d5d04e4122fc53c683b189 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Wed Apr 8 14:12:37 2026 +0200 
* patch(codec-v1): vrav created new ObjectMapper for rawData 

[a86e6](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/a86e6ccb260403d) Sebastian Rydström *2026-04-09 14:22:45*

**Pull request #23: feature: Bidragsspärr and it's relevant chains implemented from v0.97 model**

* Merge in RDL/mimer-datamodels from feature/KOAN-9472-uppdatera-bidragssparrsobjekten-modellerna-enligt-senaste-fiff-version to develop 
* Squashed commit of the following: 
* commit 66361fd51ffbb6688a85429b7ce869ec4cd2f77d 
* Merge: 06995c6 34ea4f9 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Mar 31 15:21:54 2026 +0200 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9472-uppdatera-bidragssparrsobjekten-modellerna-enligt-senaste-fiff-version 
* # Conflicts: 
* #	build.gradle 
* #	gradle.properties 
* commit 06995c6823b5ebb3d45a72674141257204489c41 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 16:16:33 2026 +0100 
* feature: add test to make sure Jacksonized annotation works properly 
* commit edb4a1ab463af05a1e021ef7e5e86ef34312c9e2 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 15:48:18 2026 +0100 
* fix: fix SuperBuilder and Builder annotations. Build now builds. 
* commit 19c3f00a2db68b2435b0568f230931a4699610ba 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 15:21:08 2026 +0100 
* fix: remove NoArgsConstructors (and fix some missed getters and NotNull markers) 
* commit 9913beea51f2d64566509f5b623279ed4e347b04 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 14:48:22 2026 +0100 
* fix: get rid of unnecessary &quot;test&quot;-package 
* commit 9ef5f2f8f71d83467abf0cbb0f7b54a5e84da817 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 10:33:14 2026 +0100 
* feature: update Bidragssparr and all relevant models to follow newest(for a while, hopefully) design 
* commit 388491c3967e776bb3c4aba4d24eecf1d5310868 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Mar 23 13:14:26 2026 +0100 
* fix: Regel references moved to where they should be 
* commit 681115665ae1577dd3c1c9194ae1feed916722e8 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Mar 20 14:35:16 2026 +0100 
* fix: cleanup 
* commit af3105d79afc781ba576b85ab751b2c2969b0d38 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Mar 20 14:29:19 2026 +0100 
* feature: version097fixture not meant to get committed but here we are 
* commit da199094eedd366a64d8a4133b34e1ceb0abb089 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Mar 20 14:25:20 2026 +0100 
* feature: missed one, hack together fix for git tag 
* commit d0807004a8a450aa1b1dfa7bb92b60e4dbf79802 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Mar 20 13:28:41 2026 +0100 
* feature: Bidragsspärr and it&#x27;s relevant chains implemented from v0.97 model 

[dada0](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/dada02237c0a070) Riki Rhen *2026-04-09 07:09:28*

**Pull request #24: Feature/KOAN-9363 fixa pipeline for mimerklient**

* Merge in RDL/mimer-datamodels from feature/KOAN-9363-fixa-pipeline-for-mimerklient to develop 
* Squashed commit of the following: 
* commit 0049a0dd7ebbb59c2e159deba6a7f35d5ab5d9ff 
* Author: Johansson Simon (66130117) &lt;simon.johansson@forsakringskassan.se&gt; 
* Date:   Tue Mar 31 12:55:58 2026 +0200 
* Comment about why publishing task is disabled 
* commit c896ddb8e3615125fbdad0fa733578f87cc71c16 
* Author: Johansson Simon (66130117) &lt;simon.johansson@forsakringskassan.se&gt; 
* Date:   Fri Mar 27 12:30:27 2026 +0100 
* Removed unused code 
* commit c2dec06094c76c00a4db7273cf4a8c97587c264e 
* Author: Johansson Simon (66130117) &lt;simon.johansson@forsakringskassan.se&gt; 
* Date:   Fri Mar 27 12:28:54 2026 +0100 
* refactor 
* commit 5a89f6c2718ad777c0a13ab43899a93663e74972 
* Author: Johansson Simon (66130117) &lt;simon.johansson@forsakringskassan.se&gt; 
* Date:   Thu Mar 26 16:22:44 2026 +0100 
* refactored 

[34ea4](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/34ea4f98d579525) Simon Johansson *2026-03-31 12:57:23*

**Pull request #21: Feature/KOAN-9115 hantera sonarqube duplication errors ordentligt i datamodels models v2 modulen**

* Merge in RDL/mimer-datamodels from feature/KOAN-9115-hantera-sonarqube-duplication-errors-ordentligt-i-datamodels-models-v2-modulen to develop 
* Squashed commit of the following: 
* commit c78c0132bdc5006399cb59cd509639be1f684a69 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Mar 17 14:32:02 2026 +0100 
* fix: rdl-utils from settings.gradle 
* commit c381ba0801bc91e66c6ff9bfee7f410a80377564 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Mar 17 14:01:39 2026 +0100 
* fix: conflict 
* commit cab55eade940d32c7a928f2ddac2e43583b002c2 
* Merge: 2c1679d 220f854 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Mar 17 13:54:36 2026 +0100 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9115-hantera-sonarqube-duplication-errors-ordentligt-i-datamodels-models-v2-modulen 
* # Conflicts: 
* #	gradle.properties 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produceratresultat/periodtillampliglagstiftning/PeriodTillampligLagstiftning.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produkt/Erbjudande.java 
* #	models-v1/src/main/java/se/fk/mimer/datamodel/v1/produkt/Produkt.java 
* commit 2c1679d0b9d7d534780148838ec2fee9098d0c1a 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Mar 16 13:14:11 2026 +0100 
* feature: Both model packages implement rdl.utils version of MimerException rather than an in-package solution 
* commit 31d01203d53e5e3d480c8fea5526d0a8ccb872ec 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 16 10:53:13 2026 +0100 
* chore: bump codec and models versions 

[c3737](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/c37376139ed2b5c) Riki Rhen *2026-03-17 13:45:21*

**Pull request #22: fix/bump-verison-and-publish**

* Merge in RDL/mimer-datamodels from fix/bump-verison-and-publish to develop 
* Squashed commit of the following: 
* commit 89a4944aa3376c71dbd2b05a183d576192bfd166 
* Author: Florberg Jack (66142854) &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Tue Mar 17 08:34:17 2026 +0100 
* bump version 

[220f8](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/220f854163f427f) Jack Florberg *2026-03-17 07:40:58*

**Pull request #16: feature/KOAN-9120-datamodels-model-v2-enum-sortering**

* Merge in RDL/mimer-datamodels from feature/KOAN-9120-datamodels-model-v2-enum-sortering to develop 
* Squashed commit of the following: 
* commit 8613f8b6197df54098bed32e7f7fdb5d0e2b3196 
* Merge: fbda3ff c15b9d2 
* Author: Florberg Jack (66142854) &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Fri Mar 13 15:33:42 2026 +0100 
* Merge branch &#x27;develop&#x27; into feature/KOAN-9120-datamodels-model-v2-enum-sortering 
* # Conflicts: 
* #	gradle.properties 
* commit fbda3ffa8b7d2e40742e0585f37a7f87a00a06e4 
* Author: Florberg Jack (66142854) &lt;jack.florberg@forsakringskassan.se&gt; 
* Date:   Thu Mar 12 10:47:27 2026 +0100 
* Moved all enums to &quot;referensdata&quot; package. Removed &quot;E&quot; prefix 

[f6da4](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/f6da40bf1096f30) Jack Florberg *2026-03-17 07:23:08*

**Pull request #20: chore: bump codec and models versions**

* Merge in RDL/mimer-datamodels from chore/bump-codec-models-version to develop 
* Squashed commit of the following: 
* commit 31d01203d53e5e3d480c8fea5526d0a8ccb872ec 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 16 10:53:13 2026 +0100 
* chore: bump codec and models versions 

[e25e2](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e25e228c06822f1) Sebastian Rydström *2026-03-16 15:30:27*

**Pull request #19: jackson deserialization of dataleverans fixed**

* Merge in RDL/mimer-datamodels from fix/jackson-dataleverans-deserialization to develop 
* Squashed commit of the following: 
* commit a862beaace5220e1ff9936e56a87b5cda4160ab2 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Mar 13 15:42:23 2026 +0100 
* jackson deserialization of dataleverans fixed 

[41971](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/41971d080455a2a) Sebastian Rydström *2026-03-16 09:26:06*

**Pull request #18: Feature/KOAN-9052 publicering och readme**

* Merge in RDL/mimer-datamodels from feature/KOAN-9052-publicering-och-readme to develop 
* Squashed commit of the following: 
* commit e45515ded1a54442b135c15e68f1f2d2f7ee8e2b 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Wed Mar 11 08:57:18 2026 +0100 
* fix(readme): fix correct spelling in README 
* commit e7025049ea8c6a07e50ae74ae0f6c8fc2b00345c 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Mar 6 11:14:55 2026 +0100 
* docs(readme): document architecture and versioning strategy 
* commit f4838b627c150b50fdc30d4717e7eb58b569f10e 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Mar 6 11:12:36 2026 +0100 
* fix(codec-v1): allow transportVersion minor updates 
* commit 8818257858445168feb2883f376ad808846721bf 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Mar 5 15:05:17 2026 +0100 
* build(gradle): fix codec dependencies and bump to 0.1.1 
* commit 0fb276ce8dd4165d605f7a7882ec3fa540a8f6eb 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Wed Mar 4 18:34:34 2026 +0100 
* build(gradle): add publishing for models-v1 and codec-v1 

[c15b9](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/c15b9d224410ea0) Sebastian Rydström *2026-03-13 14:16:53*

**Pull request #17: Refactor/KOAN-9304 pre prod och modulstruktur**

* Merge in RDL/mimer-datamodels from refactor/KOAN-9304-pre-prod-och-modulstruktur to develop 
* Squashed commit of the following: 
* commit ff0dfd2cbdf6fe01ff151d66eee3fd8db808e7be 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Tue Mar 3 18:12:01 2026 +0100 
* fix(codec-v1): added correct description for running pretty printing for test 
* commit b227553b8c062a20513ab43cf8cf1e4370d96a32 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Tue Mar 3 18:09:34 2026 +0100 
* refactor(codec-v1): transportVersion and modelVersion now have pre-prod values 
* commit f911c03b4a116c9a19bd23741fc2a01d368d24fe 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Tue Mar 3 18:03:21 2026 +0100 
* refactor(all modules): rename modules to v1/legacy 

[02e91](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/02e91aad820ba86) Sebastian Rydström *2026-03-04 14:53:33*

**Pull request #13: feature/KOAN-9051-v2-codec-och-kontrakt**

* Merge in RDL/mimer-datamodels from feature/KOAN-9051-v2-codec-och-kontrakt to develop 
* Squashed commit of the following: 
* commit 54953042c74e5793f3efeffdde5b13df1936ddc8 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 2 12:46:22 2026 +0100 
* fix(ci): adjust sonar coverage exclusions 
* commit cc027afb25b76f7a149fbfdd32407c6da1519ed4 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 2 11:34:09 2026 +0100 
* fix(ci): fix pipeline validation for root group 
* commit 5ef210e7adc768ebe866390c3f71268b1a46bfb8 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 2 11:23:40 2026 +0100 
* fix(ci): second attempt to fix pipeline validation for root version 
* commit 9d4665fe25cb1d917bf6d6254192840b4a67a285 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Mon Mar 2 11:05:33 2026 +0100 
* fix(ci): add root version for helm/pipeline validation 
* commit f284676ee44a5d090a747f213d3aa149d11be0a1 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Feb 26 17:41:22 2026 +0100 
* feature(codec-v2): switch JSON-LD @type from IRI to URN-based typeId 
* commit 6127f153f65763a3a5a67fc5b9611ea04fd582a9 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Feb 26 15:26:42 2026 +0100 
* docs(codec-v2): add Javadoc for public APIs and core components 
* commit 34b6f3c3c88933d9b376908461e30b8baac0ba1f 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Feb 26 11:00:10 2026 +0100 
* chore(codec-v2): set correct version family for codec-v2 and models-v2 
* commit e7477ef543d2d1fefee4bfb36cfcfe296b10541a 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Feb 26 10:59:16 2026 +0100 
* fix(codec-v2): fixes from review feedback 
* commit 9432cd71d91b0f253e09ecde06355b72600c43e9 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Feb 20 13:40:59 2026 +0100 
* feature(codec-v2): implement codec-v2 for JSON-LD transport and validation 
* commit 3c608d35768a8cca91299b60efd84a32df0a79bc 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Feb 13 15:06:06 2026 +0100 
* refactor(codec-v2): move some deserialization logic into codec module 
* commit f6eac7f0398451bdaea3eb5f395b4cdf45626801 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Feb 13 15:04:36 2026 +0100 
* refactor(models-v2): cleanup, restructure and renaming 
* commit 084275496fd4b79662e413a2946ba4eef6112846 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 16:41:03 2026 +0100 
* refactor(gradle): unify versioning via gradle.properties and cleanup of build.gradle files 

[f4321](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/f4321dc55b67e94) Sebastian Rydström *2026-03-04 13:23:21*

**Pull request #14: fix: Turn "kundid" in Person.java to be NotNull annotated.**

* Merge in RDL/mimer-datamodels from hotfix/KOAN-9119-undersoka-fysiskpersonvalidatortest-s-tva-sista-test-cases-och-ratta-dem to develop 
* Squashed commit of the following: 
* commit b5ca98dd5e0379f803f170d28fcd4ce8bfb605f0 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Feb 11 08:53:49 2026 +0100 
* fix: Turn &quot;kundid&quot; in Person.java to be NotNull annotated. Should fix bug warning about Optional being null 

[65ae2](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/65ae21670fd1f5f) Riki Rhen *2026-02-11 09:39:46*

**Pull request #12: feature: models-v2 populated, KlassificeratObjekt implemented and tests adapted.**

* Merge in RDL/mimer-datamodels from feature/KOAN-9050-migrera-v2-modeller-grund-sammansatta-modellstrukturer to develop 
* Squashed commit of the following: 
* commit e58d30bd8ed356a78e9b9c0789c9396044933b0a 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 13:26:19 2026 +0100 
* fix: FysiskPersonValidatorTest cases been adjusted just to get it to build and have this ticket stop blocking more work. 
* commit becbb4d1709022c5304c425d4f2a37d5759fb6a5 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 10:45:36 2026 +0100 
* fix: sort out the possible NPE bug in FysiskPersonValidator and hack together a solution for the duplicate code lines that eventually will be changed. 
* commit 97fdcc3a38279dc1ffb1a164d260b7ab3da003b8 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 09:41:54 2026 +0100 
* fix: bump versions in all relevant locations to see if pipeline accepts one of them. 
* commit b1280cedd9aed4a4cf9254111c378866b5191bd4 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 09:38:08 2026 +0100 
* fix: bad developer :( 
* commit 2e623849bf18a90e3813967ff19e8009fa760534 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Feb 6 08:55:25 2026 +0100 
* refactor: Change enum formats, adjust tests to work with new format. 
* commit ad2fa5f37377887f8073b074170b8c37c35ac212 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Feb 4 15:24:09 2026 +0100 
* fix: Remove the wrong implementation of KlassificeratObjekt. Re-implement DataObject interface to classes that are not meant to extend KlassificeratObjekt. 
* commit c6f4fb1f6ae9cd570c70265d99541cb6f4871c45 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Feb 4 13:47:42 2026 +0100 
* fix: Move some packages around to make them follow the hierarchy. More missed Builder annotations 
* commit 07218888a7c9e46314d31c7b8f109157339674c3 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Feb 4 13:35:50 2026 +0100 
* fix: Some missed builder annotations and revert an odd version bump on v1-models 
* commit 353ce3e67b5a819e56267fc7b88aad47309af998 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Wed Feb 4 08:47:19 2026 +0100 
* fix: Krav back to ProduceratResultat package 
* commit 39a5ed9a0d3472a95eeb6498fd5b0ce1589ed543 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Feb 3 15:48:46 2026 +0100 
* feature: models-v2 populated, KlassificeratObjekt implemented and tests adapted. 

[fe5e8](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/fe5e8b731c73d6c) Riki Rhen *2026-02-06 13:05:03*

**Pull request #11: refactor/KOAN-9048-versionerade-moduler**

* Merge in RDL/mimer-datamodels from refactor/KOAN-9048-versionerade-moduler to develop 
* Squashed commit of the following: 
* commit 746293661b01a34d6e48f980f5c52d13cc2e00cd 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Fri Jan 30 11:28:47 2026 +0100 
* bumped version for pipeline 
* commit 269fc3ef0985702c5fb340a97e8517d6f4d24514 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Jan 29 19:41:34 2026 +0100 
* refactor(gradle): centralize build config and fix jandex/javadoc task ordering 
* commit d753b4f3beebf22f80bdf7668f1421d32c90710e 
* Author: Rydström Sebastian (66142853) &lt;sebastian.rydstrom@forsakringskassan.se&gt; 
* Date:   Thu Jan 29 15:34:07 2026 +0100 
* refactor: rename lib to models-v1 and add empty v2 modules 

[385e1](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/385e1ddd9b83fc8) Sebastian Rydström *2026-02-02 13:37:35*

**Pull request #10: feature: bidragsspärr + enums**

* Merge in RDL/mimer-datamodels from feature/KOAN-8768-skapa-bidragsparrsmodell to develop 
* Squashed commit of the following: 
* commit c09ef60f6bc63b0c2063128751b2486143614694 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Tue Jan 13 14:46:52 2026 +0100 
* fix: tests for Bidragssparr 
* commit f13d8a462b10d7a17ec0e86f5acccfecdffd3e69 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Fri Dec 19 11:12:46 2025 +0100 
* fix: gradle.properties fields 
* commit 264b8de79dc2e07ad4703e5e59bb74fdd415948c 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Dec 8 13:52:16 2025 +0100 
* fix: typo 
* commit c52c29a28ab149301612c22b493feb8ab07c3876 
* Author: Rhen Riki (66142852) &lt;riki.rhen@forsakringskassan.se&gt; 
* Date:   Mon Dec 8 12:54:04 2025 +0100 
* feature: bidragsspärr + enums 

[6670d](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/6670db3d5d35a78) Riki Rhen *2026-01-13 13:59:41*

**Pull request #7: Feature/fixed models for grafanalys**

* Merge in RDL/mimer-datamodels from feature/fixed-models-for-grafanalys to develop 
* Squashed commit of the following: 
* commit 45125b9e7da67ae02c5a0f578f3767aa7df95680 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Tue Nov 11 09:33:54 2025 +0100 
* bumped the wrong version 
* commit 5647ed2e6217ecf12373ae4ca84d6bcb96f8d909 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Tue Nov 11 09:10:21 2025 +0100 
* pipeline workaround 
* commit 9257ac10fc9d674f2104a3da6e0c4f0073ca839c 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Fri Nov 7 12:53:24 2025 +0100 
* using new catalog 
* commit 2af43676625c2f09078b0d1a981320e9056ef3d1 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Wed Nov 5 12:48:07 2025 +0100 
* fixed avslagsanledning and test 
* commit ab9436a40c0dfd61d7c4121bd5f4543841e99ec6 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Wed Oct 29 15:26:45 2025 +0100 
* fixed id validation of person 
* commit 90327a7a4c7d0caed6984b005e17a2d6a3b025ed 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Wed Oct 29 15:15:58 2025 +0100 
* fixed models for grafanalys 

[e29f9](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/e29f95aab7b88e6) Joar Henriksson *2025-11-11 08:48:11*

**Pull request #3: step up gradle versions globally to 1.0.0**

* Merge in RDL/mimer-datamodels from feature/KOAN-8175-stega-version-globalt-mimer-datamodels to develop 
* Squashed commit of the following: 
* commit e5f610f684f2b6d6d12e0d6ce27fd4f9ffdb714e 
* Author: 66136963 &lt;simegnew.estifanos@forsakringskassan.se&gt; 
* Date:   Mon Jun 23 11:25:08 2025 +0200 
* step up versions globally to 1.0.0 

[73090](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/7309041b9fb360d) Simegnew Estifanos *2025-06-23 14:25:48*

**Pull request #2: set timezone to +2:00**

* Merge in RDL/mimer-datamodels from feature/date-deserialization to develop 
* Squashed commit of the following: 
* commit a9268320b8f2e1a25928ee7343987d9d5640c9f2 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Mon Jun 23 11:28:45 2025 +0200 
* fixed tests 
* commit 3176d6b664fe3b815b025c018bd70e352d4b01f4 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Mon Jun 23 08:18:47 2025 +0200 
* typo fix 
* commit 033b8de20a6217bd7d65105a5e65986614a7db67 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Tue Jun 17 15:17:15 2025 +0200 
* bump version 
* commit 1039f168737b310452a1bad9b5c69a820c053a7d 
* Author: Henriksson Joar (4004) &lt;199506187393@ads.sfa.se&gt; 
* Date:   Tue Jun 17 15:15:07 2025 +0200 
* set timezone to +2:00 

[480ad](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/480ada28850caab) Joar Henriksson *2025-06-23 10:40:03*

**Pull request #1: Feature/add datamodels to lib**

* Merge in RDL/mimer-datamodels from feature/add-datamodels-to-lib to develop 
* Squashed commit of the following: 
* commit e4c7e8da91b78530a45c67c25fd22bad59ac1d8c 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Wed Jun 11 01:03:12 2025 +0200 
* Removed duplicate 
* commit 9be7cbd7c39136d64c7e641de76e5393de7e155b 
* Merge: 8c77e84 1f1b2fb 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Wed Jun 11 00:16:08 2025 +0200 
* Merge branch &#x27;feature/add-datamodels-to-lib&#x27; of ssh://scm.sfa.se:7999/rdl/mimer-datamodels into feature/add-datamodels-to-lib 
* Jacoco changes 
* commit 8c77e8474b61bf30c28c6be6af2b50cb3750cf56 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Wed Jun 11 00:15:02 2025 +0200 
* Jacoco config 
* commit 1f1b2fb7bf2f4404e91563ae0ac4431ae9b9186c 
* Author: Bissmark Joakim (66132307) &lt;joakim.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 23:51:20 2025 +0200 
* la till konfig för jacocoTestReport 
* commit 8dc76bcc51fb2bcfc0142c82e9e283172867afe8 
* Author: Bissmark Joakim (66132307) &lt;joakim.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 23:32:25 2025 +0200 
* la till jacoco plugin 
* commit 03edb30966aa262ad3db087ad047df6fd330d699 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 21:06:21 2025 +0200 
* Added settings for Sonar test 
* commit 35868b28f23bc24677d4a30cc9ff36619c2e04b1 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 14:00:04 2025 +0200 
* Code cleanup 
* commit b458f4dcb17a6dc4e04d4b256b7b160585ea57ab 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 13:53:35 2025 +0200 
* Improved kontouppgift Deserializer test 
* commit 4581b7eae51fa5e00287d64003963622075f1c9c 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 13:46:32 2025 +0200 
* Improved time Deserializer test 
* commit 0d45063ea3b1698470a3923f9c298cb59c2eba6b 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 13:44:20 2025 +0200 
* Added MimerException 
* commit 1f88dc9d98826b733ba20506f18da6ad6f328124 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 13:43:17 2025 +0200 
* Changes to handle serialization to LocalDateTime and LocalDate 
* commit cbe5cb7fa762d2f811a91330d875c265be5b47ad 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 09:42:21 2025 +0200 
* Added test classes 
* commit 0e77ffba6e996ea207bb7ca4ec8eeaad6cc7bd59 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 10 09:40:48 2025 +0200 
* Changes for Optional String handling 
* commit 8cee3fdf8d341529f611975245dbb2e4ffa915b8 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 3 20:00:14 2025 +0200 
* Changed exclusion value for Sonar 
* commit 3064a52f964504363ffa0ab3f9bbfba16cb80b83 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Tue Jun 3 11:45:10 2025 +0200 
* Excluded lib folder from Sonar 
* commit 0393c344130d49693eda8b0371f071220c6a135f 
* Author: Bissmark Joakim (66132307) &lt;joakim.bissmark@forsakringskassan.se&gt; 
* Date:   Mon Jun 2 23:21:36 2025 +0200 
* fixed a failing test 
* commit e9373d0f7de6d01505d022ac474f8791e2760576 
* Author: Bissmark Joakim (66132307) &lt;joakim.bissmark@forsakringskassan.se&gt; 
* Date:   Mon Jun 2 22:45:14 2025 +0200 
* fixed a bug found by sonar where an optional was checked if null 
* commit 41e738e71e8bad2539b6618ff65ca345605c41eb 
* Author: Bissmark Joakim (66132307) &lt;joakim.bissmark@forsakringskassan.se&gt; 
* Date:   Mon Jun 2 22:08:20 2025 +0200 
* added sonar properties 
* commit c037af3f94cbcc6ec8263076507fb0e8d56976b4 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Mon Jun 2 13:56:53 2025 +0200 
* Added missing dependencies 
* commit 0e0c54e77bdfd2e3f279ebde45abf90871bac39f 
* Author: Jonas Bissmark &lt;jonas.bissmark@forsakringskassan.se&gt; 
* Date:   Mon Jun 2 11:15:27 2025 +0200 
* Added missing dependencies 
* ... and 6 more commits 

[50cec](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/50cec30f55cd8e4) Joar Henriksson *2025-06-11 06:09:39*

**Initial commit**


[5d0c7](https://github.com/Forsakringskassan/rimfrost-datamodels/commit/5d0c785d28bd7b7) Johansson Simon (66130117) *2025-05-14 08:05:37*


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