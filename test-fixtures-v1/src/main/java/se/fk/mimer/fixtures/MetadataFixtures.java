package se.fk.mimer.fixtures;

import se.fk.mimer.datamodel.dto.Metadata;
import se.fk.mimer.fixtures.utils.TestValues;

import java.time.Instant;

public class MetadataFixtures
{
    private MetadataFixtures() {}

    public static final Metadata METADATA = metadataSJP();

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
