package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.IDTyp;
import se.fk.mimer.datamodel.referensdata.IDTyper;
import se.fk.mimer.datamodel.referensdata.organisation.Organisationer;
import se.fk.mimer.fixtures.utils.CompleteFixtureIDValues;

public class IDTypFixtures
{
    public IDTypFixtures()
    {
    }

    public static IDTyp ID_TYP_KUNDID;
    public static IDTyp ID_TYP_KORTNUMMER;
    public static IDTyp ID_TYP_PERSONNUMMER;
    public static IDTyp ID_TYP_ORGANISATIONSNUMMER;

    public static IDTyp createIdTypKundid()
    {
        if( ID_TYP_KUNDID == null )
        {
            ID_TYP_KUNDID = IDTyp.builder()
                    .id( CompleteFixtureIDValues.IDTYPER_KUNDID_ID )
                    .version( 1 )
                    .idTyp( IDTyper.KUNDID )
                    .varde( "1942011014444" )
                    .avserOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .build();
        }
        return ID_TYP_KUNDID;
    }

    public static IDTyp createIdTypKortnummer()
    {
        if ( ID_TYP_KORTNUMMER == null )
        {
            ID_TYP_KORTNUMMER = IDTyp.builder()
                    .id( CompleteFixtureIDValues.IDTYPER_KORTNUMMER_ID )
                    .version( 1 )
                    .idTyp( IDTyper.KORTNUMMER )
                    .varde( "5555112233")
                    .avserOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .build();
        }
        return ID_TYP_KORTNUMMER;
    }

    public static IDTyp createIdTypPersonnummer()
    {
        if( ID_TYP_PERSONNUMMER == null )
        {
            ID_TYP_PERSONNUMMER = IDTyp.builder()
                    .id( CompleteFixtureIDValues.IDTYPER_PERSONNUMMER_ID )
                    .version( 1 )
                    .idTyp( IDTyper.PERSONNUMMER )
                    .varde( "19420101-4444" )
                    .avserOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .build();
        }
        return ID_TYP_PERSONNUMMER;
    }

    public static IDTyp createIdTypOrganisationsnummer()
    {
        if ( ID_TYP_ORGANISATIONSNUMMER == null )
        {
            ID_TYP_ORGANISATIONSNUMMER = IDTyp.builder()
                    .id( CompleteFixtureIDValues.IDTYPER_ORGNR_ID )
                    .version( 1 )
                    .idTyp( IDTyper.ORGANISATIONSNUMMER )
                    .varde( "123456-7890" )
                    .avserOrganisation( Organisationer.FORSAKRINGSKASSAN )
                    .build();
        }
        return ID_TYP_ORGANISATIONSNUMMER;
    }
}
