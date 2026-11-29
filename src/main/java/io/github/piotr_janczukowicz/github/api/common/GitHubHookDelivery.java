package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubHookDelivery(
        long id,
        String guid,
        Instant deliveredAt,
        boolean redelivery,
        double duration,
        String status,
        int statusCode,
        String event,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String action,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long installationId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long repositoryId,
        @Nullable Instant throttledAt,
        @Nullable String url,
        GitHubHookDeliveryMessage request,
        GitHubHookDeliveryResponseMessage response) {
    public GitHubHookDelivery {
        requireNonNull(guid, "guid");
        requireNonNull(deliveredAt, "deliveredAt");
        requireNonNull(status, "status");
        requireNonNull(event, "event");
        requireNonNull(request, "request");
        requireNonNull(response, "response");
    }
}
