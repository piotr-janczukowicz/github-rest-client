package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubAuditLogEvent(
        @JsonProperty("@timestamp") @EpochInstant(EpochUnit.MILLIS) @Nullable Instant timestamp,

        @Nullable String action,
        @Nullable Boolean active,
        @Nullable Boolean activeWas,
        @Nullable String actor,
        @Nullable Long actorId,
        @Nullable GitHubAuditLogEventActorLocation actorLocation,
        @Nullable Map<String, Object> data,
        @Nullable Long orgId,
        @Nullable Long userId,
        @Nullable Long businessId,
        @Nullable String blockedUser,
        @Nullable String business,

        @Nullable List<Map<String, Object>> config,

        @Nullable List<Map<String, Object>> configWas,

        @Nullable String contentType,
        @Nullable String operationType,
        @Nullable Long createdAt,
        @Nullable String deployKeyFingerprint,
        @JsonProperty("_document_id") @Nullable String documentId,
        @Nullable String emoji,

        @Nullable List<Map<String, Object>> events,

        @Nullable List<Map<String, Object>> eventsWere,

        @Nullable String explanation,
        @Nullable String fingerprint,
        @Nullable Long hookId,
        @Nullable Boolean limitedAvailability,
        @Nullable String message,
        @Nullable String name,
        @Nullable String oldUser,
        @Nullable String opensshPublicKey,
        @Nullable String org,
        @Nullable String previousVisibility,
        @Nullable Boolean readOnly,
        @Nullable String repo,
        @Nullable String repository,
        @Nullable Boolean repositoryPublic,
        @Nullable String targetLogin,
        @Nullable String team,
        @Nullable Integer transportProtocol,
        @Nullable String transportProtocolName,
        @Nullable String user,
        @Nullable String visibility) {}
