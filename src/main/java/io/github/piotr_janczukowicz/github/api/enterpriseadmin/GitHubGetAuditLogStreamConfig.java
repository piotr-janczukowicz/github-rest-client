package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubGetAuditLogStreamConfig(
        long id,
        String streamType,
        String streamDetails,
        boolean enabled,
        Instant createdAt,
        Instant updatedAt,
        @Nullable Instant pausedAt) {
    public GitHubGetAuditLogStreamConfig {
        requireNonNull(streamType, "streamType");
        requireNonNull(streamDetails, "streamDetails");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
