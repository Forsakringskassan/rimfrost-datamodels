package se.fk.mimer.datamodel.fixtures;

import se.fk.mimer.datamodel.fixtures.dto.Metadata;

import java.time.Instant;

public class MetadataFixtures
{
    private MetadataFixtures() {}

    // SJP
    public static Metadata metadataSJP() {
        return Metadata.builder()
                .producentId( "SJP" )
                .publicerareId( "sjukpenning-1234" )
                .eventId( TestValues.uuidString() )
                .createdAt( Instant.now() )
                .breadcrumbId( "breadcrumb-" + TestValues.uuidString())
                .korrelationsId( "korr-" + TestValues.uuidString())
                .build();
    }
}
