package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.organisation.JuridiskFormkod;
import se.fk.mimer.datamodel.organisation.Organisation;
import se.fk.mimer.datamodel.organisation.OrganisationsForm;
import se.fk.mimer.datamodel.organisation.OrganisationsIdentitet;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.person.Funktionar;
import se.fk.mimer.datamodel.referensdata.organisation.JuridiskFormkodKoder;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsFormkoder;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;

public class OrganisationsFixtures
{
    public OrganisationsFixtures()
    {
    }

    public static OrganisationsForm ORGANISATIONS_FORM;
    public static JuridiskFormkod JURIDISK_FORMKOD;
    public static OrganisationsIdentitet ORGANISATIONS_IDENTITET;
    public static Organisation ORGANISATION;
    public static Organisationsenhet ORGANISATIONSENHET;
    public static Funktionar FUNKTIONAR;

    public static OrganisationsForm createOrganisationsForm()
    {
        if( ORGANISATIONS_FORM == null )
        {
            ORGANISATIONS_FORM = OrganisationsForm.builder()
                    .id( CompleteFixtureIDValues.ORGANISATIONSFORMKODER_ID )
                    .version( 1 )
                    .kod( OrganisationsFormkoder.A_KASSA )
                    .build();
        }
        return ORGANISATIONS_FORM;
    }

    public static JuridiskFormkod createJuridiskFormkod()
    {
        if ( JURIDISK_FORMKOD == null )
        {
            JURIDISK_FORMKOD = JuridiskFormkod.builder()
                    .id( CompleteFixtureIDValues.JURIDISKAFORMKODKODER_ID )
                    .version( 1 )
                    .kod( JuridiskFormkodKoder.AKTIEBOLAG_OVRIGA_49 )
                    .build();
        }
        return JURIDISK_FORMKOD;
    }

    public static OrganisationsIdentitet createOrganisationsIdentitet()
    {
        if ( ORGANISATIONS_IDENTITET == null )
        {
            ORGANISATIONS_IDENTITET = OrganisationsIdentitet.builder()
                    .id( CompleteFixtureIDValues.ORGANISATIONSIDENTITETSKODER_ID )
                    .version( 1 )
                    .kod( OrganisationsIdentitetsKoder.ORGANISATIONSNUMMER )
                    .varde( "ABAB" )
                    .build();
        }
        return ORGANISATIONS_IDENTITET;
    }

    public static Organisation createOrganisation()
    {
        if( ORGANISATION == null )
        {
            ORGANISATION = Organisation.builder()
                    .id( CompleteFixtureIDValues.ORGANISATION_ID )
                    .version( 1 )
                    .organisationsFormkod( createOrganisationsForm() )
                    .juridiskFormkod( createJuridiskFormkod() )
                    .organisationsIdentitetskod( createOrganisationsIdentitet() )
                    .build();
        }
        return ORGANISATION;
    }

    public static Organisationsenhet createOrganisationsenhet()
    {
        if( ORGANISATIONSENHET == null )
        {
            ORGANISATIONSENHET = Organisationsenhet.builder()
                    .id( CompleteFixtureIDValues.ORGANISATIONSENHET_ID )
                    .version( 1 )
                    .namn( "Testenhet" )
                    .kod( "TE" )
                    .tillhorOrganisation( createOrganisation() )
                    .build();
        }
        return ORGANISATIONSENHET;
    }

    public static Funktionar createFunktionar()
    {
        if( FUNKTIONAR == null )
        {
            FUNKTIONAR = Funktionar.builder()
                    .id( CompleteFixtureIDValues.FUNKTIONAR_ID )
                    .version( 1 )
                    .organisationsFormkod( OrganisationsFormkoder.FK )
                    .juridiskFormkod( JuridiskFormkodKoder.ALLMANNA_FORSAKRINGSKASSOR_85 )
                    .organisationsIdentitet( OrganisationsIdentitetsKoder.ORGANISATIONSNUMMER )
                    .harFunktionIOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .arPerson( PersonFixtures.createFysiskPerson() )
                    .build();
        }
        return FUNKTIONAR;
    }
}
