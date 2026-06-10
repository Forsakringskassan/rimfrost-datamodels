package se.fk.mimer.datamodel.fixtures.handlaggning;

import se.fk.mimer.datamodel.fixtures.IDTypFixtures;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.fixtures.utils.TestValues;
import se.fk.mimer.datamodel.handlaggning.uppgift.Tjansteanteckning;

public class TjansteanteckningFixtures
{
    public TjansteanteckningFixtures()
    {
    }

    public static Tjansteanteckning TJANSTEANTECKNING;

    public static Tjansteanteckning createTjansteanteckning()
    {
        if ( TJANSTEANTECKNING == null )
        {
            TJANSTEANTECKNING = Tjansteanteckning.builder()
                    .rubrik( "Testrubrik" )
                    .anteckning( "Testanteckning" )
                    .id( CompleteFixtureIDValues.TJANSTEANTECKNING_ID )
                    .version( 1 )
                    .skapadTS( TestValues.now() )
                    .utforare( IDTypFixtures.createIdTypKortnummer() )
                    .utforsIHandlaggning( HandlaggningFixtures.createHandlaggning() )
                    .build();
        }
        return TJANSTEANTECKNING;
    }
}
