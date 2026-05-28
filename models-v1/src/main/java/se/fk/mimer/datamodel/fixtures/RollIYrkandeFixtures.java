package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.yrkande.roller.RollIYrkande;

import java.util.UUID;

import static se.fk.mimer.datamodel.fixtures.PersonFixtures.createIdTyp;
import static se.fk.mimer.datamodel.fixtures.PersonFixtures.createPersontyp;
import static se.fk.mimer.datamodel.fixtures.YrkandeFixtures.createRollerIYrkande;

public class RollIYrkandeFixtures
{
    private RollIYrkandeFixtures() {}

    public static RollIYrkande valid()
    {
        return valid( FixtureUtil.newId(), FixtureUtil.revision1() );
    }

    public static RollIYrkande valid( UUID id, int version )
    {
        return RollIYrkande.builder()
                .id( UUID.randomUUID() )
                .individ( createIdTyp() )
                .yrkanderoll( createRollerIYrkande() )
                .avserYrkande( UUID.randomUUID() )
                .avserPersontyp( createPersontyp() )
                .build();
    }
}
