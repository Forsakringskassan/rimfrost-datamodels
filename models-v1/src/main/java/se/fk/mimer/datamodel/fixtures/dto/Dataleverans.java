package se.fk.mimer.datamodel.fixtures.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

/**
 * Yttre transportkontrakt för leverans av en förmåns data.
 *
 * <p>
 * {@code payload} innehåller base64Url-kodade UTF-8 JSON bytes av en JSON-LD-envelope
 * med fälten {@code data} och {@code rawData}.
 *
 * <p>
 * {@code transportVersion} identierar vilken version.
 *
 * <p>
 * {@code contentType} och {@code payloadEncoding} beskriver payloadens format och kodning.
 */
@Value
@Builder
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Dataleverans
{
    String transportVersion;
    Metadata metadata;
    String payload;
    String contentType;
    String payloadEncoding;

    public Dataleverans(String transportVersion, Metadata metadata, String payload, String contentType, String payloadEncoding)
    {
        this.transportVersion = Objects.requireNonNull(transportVersion, "transportVersion can't be null");
        this.metadata = Objects.requireNonNull(metadata, "metadata can't be null");
        this.payload = Objects.requireNonNull(payload, "payload can't be null");
        this.contentType = contentType;
        this.payloadEncoding = payloadEncoding;
    }
}
