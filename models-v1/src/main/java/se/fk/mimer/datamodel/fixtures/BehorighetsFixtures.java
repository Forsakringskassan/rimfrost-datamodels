package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsgrupper;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroll;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroller;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.fixtures.utils.CompleteFixtureIDValues;
import se.fk.mimer.datamodel.referensdata.anvandare.Yrkesroller;
import se.fk.mimer.datamodel.referensdata.anvandare.behorighet.Behorighetsrolltyper;

public class BehorighetsFixtures
{

    public BehorighetsFixtures(){}

    public static Yrkesroll YRKESROLL;
    public static Behorighetsgrupper BEHORIGHETSGRUPPER;
    public static Behorighetsroller BEHORIGHETSROLLER;
    public static Behorighetsroll BEHORIGHETSROLL;

    public static Yrkesroll createYrkesroll()
    {
        if( YRKESROLL == null )
        {
            YRKESROLL = Yrkesroll.builder()
                    .id( CompleteFixtureIDValues.YRKESROLLER_ID )
                    .version( 1 )
                    .yrkesroll( Yrkesroller.HANDLAGGARE )
                    .build();
        }
        return YRKESROLL;
    }

    public static Behorighetsgrupper createBehorighetsgrupper()
    {
        if ( BEHORIGHETSGRUPPER == null )
        {
            BEHORIGHETSGRUPPER = Behorighetsgrupper.builder()
                    .id( CompleteFixtureIDValues.BEHORIGHETSGRUPP_ID )
                    .version( 1 )
                    .namn( "Testbehörighetsgrupp" )
                    .beskrivning( "Testgrupp för testande under tester" )
                    .build();
        }
        return BEHORIGHETSGRUPPER;
    }

    public static Behorighetsroller createBehorighetsroller()
    {
        if ( BEHORIGHETSROLLER == null )
        {
            BEHORIGHETSROLLER = Behorighetsroller.builder()
                    .id( CompleteFixtureIDValues.BEHORIGHETSROLLER_ID )
                    .version( 1 )
                    .behorighetsrolltyp( Behorighetsrolltyper.SJP_HANDLAGGARE )
                    .build();
        }
        return BEHORIGHETSROLLER;
    }

    public static Behorighetsroll createBehorighetsroll()
    {
        if ( BEHORIGHETSROLL == null )
        {
            BEHORIGHETSROLL = Behorighetsroll.builder()
                    .id( CompleteFixtureIDValues.BEHORIGHETSROLL_ID )
                    .version( 1 )
                    .namn( "Testbehörighetsrollnamn" )
                    .beskrivning( "Testbehörighetsroll för testande under tester" )
                    .behorighetsroller( createBehorighetsroller() )
                    .tillhorBehorighetsgrupp( createBehorighetsgrupper() )
                    .build();
        }
        return BEHORIGHETSROLL;
    }
}
