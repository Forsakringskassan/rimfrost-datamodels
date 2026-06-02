package se.fk.mimer.datamodel.fixtures.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.Instant;
import java.util.Objects;

/**
 * Metadata för en leverans.
 */
@Value
@Builder
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Metadata
{
    String producentId;
    String publicerareId;
    String eventId;
    Instant createdAt;
    // PARAM i http header
    String breadcrumbId;
    String korrelationsId;
    String mimerklientVersion;
    String mimerDatamodelsVersion;

    public Metadata(String producentId, String publicerareId, String eventId, Instant createdAt,String breadcrumbId, String korrelationsId, String mimerklientVersion, String mimerDatamodelsVersion)
    {
        this.producentId = Objects.requireNonNull(producentId, "producentId can't be null");
        this.publicerareId = Objects.requireNonNull(publicerareId, "publicerareId can't be null");
        this.eventId = Objects.requireNonNull(eventId, "eventId can't be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt can't be null");
        this.breadcrumbId = breadcrumbId;
        this.korrelationsId = korrelationsId;
        this.mimerklientVersion = mimerklientVersion;
        this.mimerDatamodelsVersion = mimerDatamodelsVersion;
    }
}
