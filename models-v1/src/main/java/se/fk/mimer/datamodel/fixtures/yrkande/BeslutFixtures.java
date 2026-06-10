package se.fk.mimer.datamodel.fixtures.yrkande;

import se.fk.mimer.datamodel.fixtures.IDTypFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Avslutstyper;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Beslutsutfall;
import se.fk.mimer.datamodel.referensdata.yrkande.beslut.Versionsbeslutstyper;
import se.fk.mimer.datamodel.yrkande.beslut.Avslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslut;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutsrad;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutstyp;
import se.fk.mimer.datamodel.yrkande.beslut.Beslutsutfallstyp;

import java.util.List;

public class BeslutFixtures
{
    public BeslutFixtures()
    {
    }

    public static Avslutstyp AVSLUTSTYP;
    public static Beslutstyp BESLUTSTYP;
    public static Beslutsutfallstyp BESLUTSUTFALLSTYP;
    public static Beslutsrad BESLUTSRAD;
    public static Beslut BESLUT;

    public static Avslutstyp createAvslutstyp()
    {
        if ( AVSLUTSTYP == null )
        {
            AVSLUTSTYP = Avslutstyp.builder()
                    .id( CompleteFixtureIDValues.AVSLUTSTYPER_ID )
                    .version( 1 )
                    .avslutstyp( Avslutstyper.SAKFRAGA_PAPROVAD )
                    .build();
        }
        return AVSLUTSTYP;
    }

    public static Beslutstyp createBeslutstyp()
    {
        if ( BESLUTSTYP == null )
        {
            BESLUTSTYP = Beslutstyp.builder()
                    .id( CompleteFixtureIDValues.BESLUTSTYPER_ID )
                    .versionsbesluttyp( Versionsbeslutstyper.SLUTGILTIGT )
                    .build();
        }
        return BESLUTSTYP;
    }

    public static Beslutsutfallstyp createBeslutsutfallstyp()
    {
        if( BESLUTSUTFALLSTYP == null )
        {
            BESLUTSUTFALLSTYP = Beslutsutfallstyp.builder()
                    .id( CompleteFixtureIDValues.BESLUTSUTFALLSTYPER_ID )
                    .version( 1 )
                    .beslutsutfall( Beslutsutfall.BEVILJAT )
                    .build();
        }
        return BESLUTSUTFALLSTYP;
    }

    public static Beslutsrad createBeslutsrad()
    {
        if( BESLUTSRAD == null )
        {
            BESLUTSRAD = Beslutsrad.builder()
                    .id( CompleteFixtureIDValues.BESLUTSRAD_ID )
                    .version( 1 )
                    .avserSakfragaStallningstaganden( List.of( CompleteFixtureIDValues.BIDRAGSSPARR_ID ) )
                    .beslutstyp( createBeslutstyp() )
                    .beslutsutfallstyp( createBeslutsutfallstyp() )
                    .avslutstyp( createAvslutstyp() )
                    .build();
        }
        return BESLUTSRAD;
    }

    public static Beslut createBeslut()
    {
        if ( BESLUT == null )
        {
            BESLUT = Beslut.builder()
                    .id( CompleteFixtureIDValues.BESLUT_ID )
                    .version( 1 )
                    .beslutsDatum( TestValues.now() )
                    .beslutsfattare( IDTypFixtures.createIdTypKundid() )
                    .beslutsrader( List.of( createBeslutsrad() ) )
                    .build();
        }
        return BESLUT;
    }
}
