package se.fk.mimer.codec.registry;

import se.fk.mimer.codec.config.CodecConfig;
import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.Verksamhetslogiktyper;
import se.fk.mimer.datamodel.anvandare.Anvandare;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangderClass;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangdsgrupperClass;
import se.fk.mimer.datamodel.anvandare.Team;
import se.fk.mimer.datamodel.anvandare.Teamtyp;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsgrupper;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroll;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroller;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.handlaggning.Handlaggning;
import se.fk.mimer.datamodel.handlaggning.HandlaggningsIDTyp;
import se.fk.mimer.datamodel.handlaggning.Handlaggningsspecifikation;
import se.fk.mimer.datamodel.handlaggning.uppgift.Basuppgift;
import se.fk.mimer.datamodel.handlaggning.uppgift.FSSAInformationstyp;
import se.fk.mimer.datamodel.handlaggning.uppgift.Informationsobjekt;
import se.fk.mimer.datamodel.handlaggning.uppgift.Tjansteanteckning;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgift;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsspecifikation;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgiftsstatustyp;
import se.fk.mimer.datamodel.handlaggning.uppgift.processbeskrivning.AbstraktProcessbeskrivning;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.inkomst.InkomstAvKapital;
import se.fk.mimer.datamodel.inkomst.InkomstAvNaringsverksamhet;
import se.fk.mimer.datamodel.inkomst.InkomstAvTjanst;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLon;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLoneforman;
import se.fk.mimer.datamodel.inkomst.anstallning.AvtaladLoneformanstyp;
import se.fk.mimer.datamodel.inkomst.anstallning.Bisyssla;
import se.fk.mimer.datamodel.inkomst.ersattning.Ersattningsrad;
import se.fk.mimer.datamodel.inkomst.ersattning.ErsattningsradTyp;
import se.fk.mimer.datamodel.inkomst.ersattning.SpecificeradErsattningsperiod;
import se.fk.mimer.datamodel.inkomst.ersattning.UtbetaldAllmanErsattning;
import se.fk.mimer.datamodel.inkomst.ersattning.UtbetaldAllmanErsattningsrad;
import se.fk.mimer.datamodel.organisation.JuridiskFormkod;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.organisation.OrganisationsForm;
import se.fk.mimer.datamodel.organisation.OrganisationsIdentitet;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.EnskildNaringsidkare;
import se.fk.mimer.datamodel.person.Funktionar;
import se.fk.mimer.datamodel.person.FysiskPerson;
import se.fk.mimer.datamodel.person.Individ;
import se.fk.mimer.datamodel.person.Persontyp;
import se.fk.mimer.datamodel.person.adress.Adress;
import se.fk.mimer.datamodel.person.adress.Folkbokforingsadress;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangderEnum;
import se.fk.mimer.datamodel.referensdata.anvandare.ErbjudnaDatamangdsgrupperEnum;
import se.fk.mimer.datamodel.referensdata.forman.Ingangstyper;
import se.fk.mimer.datamodel.referensdata.forman.Produkttyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetyper;
import se.fk.mimer.datamodel.referensdata.forman.Sakfragetypkategorier;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bidragssparrstyper;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Beloppstyper;
import se.fk.mimer.datamodel.referensdata.handlaggning.HandlaggningsIDTyper;
import se.fk.mimer.datamodel.referensdata.handlaggning.Regelutfallstyper;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningsradtyper;
import se.fk.mimer.datamodel.referensdata.inkomst.Ersattningstyper;
import se.fk.mimer.datamodel.referensdata.inkomst.Loneformaner;
import se.fk.mimer.datamodel.referensdata.organisation.JuridiskFormkodKoder;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsFormkoder;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationsenheter;
import se.fk.mimer.datamodel.referensdata.person.Foretradartyp;
import se.fk.mimer.datamodel.referensdata.person.Funktionarstyp;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.Stallningstagandetyper;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretLivscykelstatus;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretOrdertyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretPlikttyp;
import se.fk.mimer.datamodel.referensdata.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaretTjanstgoringstyp;
import se.fk.mimer.datamodel.regel.Lagrum;
import se.fk.mimer.datamodel.regel.ParagrafArtikel;
import se.fk.mimer.datamodel.regel.Punkt;
import se.fk.mimer.datamodel.regel.Regel;
import se.fk.mimer.datamodel.regel.Stycke;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.Betalningsbelopp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SFBInkomsttyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SjukpenninggrundandeInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.AnledningIngenBidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.Bidragssparr;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr.GrundForBidragssparrutredning;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.Beloppstyp;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.RattenTillPeriod;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Berakningsgrund;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.Stallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeIHandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenBosattningOchEllerArbeteISverige;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenInkomst;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKostnad;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.StallningstagnaInkomsttyper;
import se.fk.mimer.datamodel.referensdata.sakfraga.stallningstagande.StallningstagnaKostnadstyper;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaret;
import se.fk.mimer.datamodel.yrkande.Avsiktstyp;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.datamodel.yrkande.Yrkandestatus;
import se.fk.mimer.datamodel.yrkande.beslut.Avslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslut;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutsrad;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutsutfallstyp;
import se.fk.mimer.datamodel.yrkande.roller.RollIResultatet;
import se.fk.mimer.datamodel.yrkande.roller.RollIYrkande;
import se.fk.mimer.datamodel.yrkande.roller.Yrkanderoll;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public final class CodecRegistries
{
    private CodecRegistries()
    {
    }

    public static VariantRegistry createVariantRegistry()
    {
        Set<Class<?>> classList = Set.of(
                Bisyssla.class,
                Anstallning.class,
                InkomstAvKapital.class,
                InkomstAvNaringsverksamhet.class,
                InkomstAvTjanst.class,
                Folkbokforingsadress.class,
                Tjansteanteckning.class,
                Uppgift.class,
                ParagrafArtikel.class,
                Stycke.class,
                Punkt.class,
                SakfragaIHandlaggningen.class,
                RattenTillPeriod.class,
                Ersattning.class,
                Bidragssparr.class,
                Betalningsbelopp.class,
                StallningstagandeIHandlaggningen.class,
                SjukpenninggrundandeInkomst.class,
                StallningstagenKostnad.class,
                StallningstagenInkomst.class,
                StallningstagenBosattningOchEllerArbeteISverige.class,
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class,
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class
        );

        Map<Class<?>, String> classToVariant = classListToMap( classList );
        Map<String, Class<?>> variantToClass = reverse( classToVariant );

        return new DefaultVariantRegistry( classToVariant, variantToClass );
    }

    public static TypeRegistry createTypeRegistry()
    {
        String modelVersion = CodecConfig.MODEL_VERSION;

        Set<Class<?>> classList = Set.of(
                EnskildNaringsidkare.class,
                Individ.class,
                Anvandare.class,
                ErbjudnaDatamangdsgrupperClass.class,
                ErbjudnaDatamangderClass.class,
                ErbjudnaDatamangderEnum.class,
                ErbjudnaDatamangdsgrupperEnum.class,
                Team.class,
                Teamtyp.class,
                Behorighetsgrupper.class,
                Behorighetsroll.class,
                Behorighetsroller.class,
                Yrkesroll.class,
                Produkt.class,
                Produkttyper.class,
                Ingang.class,
                Sakfragetyp.class,
                Handlaggning.class,
                HandlaggningsIDTyp.class,
                Handlaggningsspecifikation.class,
                AbstraktProcessbeskrivning.class,
                Regelutfallstyp.class,
                Basuppgift.class,
                FSSAInformationstyp.class,
                Informationsobjekt.class,
                Tjansteanteckning.class,
                Uppgift.class,
                Uppgiftsspecifikation.class,
                Uppgiftsstatustyp.class,
                Anstallning.class,
                AvtaladLon.class,
                AvtaladLoneforman.class,
                AvtaladLoneformanstyp.class,
                Bisyssla.class,
                Ersattningsrad.class,
                ErsattningsradTyp.class,
                SpecificeradErsattningsperiod.class,
                UtbetaldAllmanErsattning.class,
                UtbetaldAllmanErsattningsrad.class,
                Inkomst.class,
                InkomstAvKapital.class,
                InkomstAvNaringsverksamhet.class,
                InkomstAvTjanst.class,
                JuridiskFormkod.class,
                Organisation.class,
                Organisationsenhet.class,
                OrganisationsForm.class,
                OrganisationsIdentitet.class,
                Adress.class,
                Folkbokforingsadress.class,
                Funktionar.class,
                FysiskPerson.class,
                Persontyp.class,
                Lagrum.class,
                ParagrafArtikel.class,
                Punkt.class,
                Regel.class,
                Stycke.class,
                AnledningIngenBidragssparr.class,
                Bidragssparr.class,
                GrundForBidragssparrutredning.class,
                Betalningsbelopp.class,
                SFBInkomsttyp.class,
                SjukpenninggrundandeInkomst.class,
                Ersattning.class,
                Beloppstyp.class,
                RattenTillPeriod.class,
                SakfragaIHandlaggningen.class,
                Stallningstagande.class,
                StallningstagandeIHandlaggningen.class,
                StallningstagenBosattningOchEllerArbeteISverige.class,
                StallningstagenInkomst.class,
                StallningstagenKostnad.class,
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class,
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class,
                StallningstagnaInkomsttyper.class,
                StallningstagnaKostnadstyper.class,
                SakfragaStallningstagande.class,
                TjanstgoringITotalforsvaret.class,
                TjanstgoringITotalforsvaretLivscykelstatus.class,
                TjanstgoringITotalforsvaretOrdertyp.class,
                TjanstgoringITotalforsvaretPlikttyp.class,
                TjanstgoringITotalforsvaretTjanstgoringstyp.class,
                Yrkande.class,
                Avslutstyp.class,
                Beslut.class,
                Beslutsrad.class,
                Beslutstyp.class,
                Beslutsutfallstyp.class,
                Yrkanderoll.class,
                RollIYrkande.class,
                RollIResultatet.class,
                Avsiktstyp.class,
                Yrkandestatus.class,
                Berakningsgrund.class,
                IDTyp.class,
                Periodisering.class,
                Verksamhetslogiktyper.class,
                Bidragssparrstyper.class,
                Sakfragetyper.class,
                Sakfragetypkategorier.class,
                Ingangstyper.class,
                Organisationer.class,
                Organisationsenheter.class,
                OrganisationsFormkoder.class,
                OrganisationsIdentitetsKoder.class,
                JuridiskFormkodKoder.class,
                Beloppstyper.class,
                HandlaggningsIDTyper.class,
                Regelutfallstyper.class,
                Ersattningsradtyper.class,
                Ersattningstyper.class,
                Loneformaner.class,
                Foretradartyp.class,
                Funktionarstyp.class,
                Stallningstagandetyper.class
        );

        Map<Class<?>, String> classToTypeToken = classListToMap( classList );
        Map<String, Class<?>> typeTokenToClass = reverse( classToTypeToken );

        return new DefaultTypeRegistry( modelVersion, classToTypeToken, typeTokenToClass );
    }

    private static Map<Class<?>, String> classListToMap( Set<Class<?>> l )
    {
        return l.stream().collect(
                Collectors.toUnmodifiableMap(
                        e -> e, Class::getSimpleName
                )
        );
    }

    private static Map<String, Class<?>> reverse( Map<Class<?>, String> map )
    {
        Map<String, Class<?>> reversed = new HashMap<>();
        for( Map.Entry<Class<?>, String> entry : map.entrySet() )
        {
            if( reversed.put( entry.getValue(), entry.getKey() ) != null )
            {
                throw new IllegalStateException(
                        "Duplicate type token: " + entry.getValue()
                );
            }
        }
        return Collections.unmodifiableMap( reversed );
    }
}
