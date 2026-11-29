package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationPermissions;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateFromManifestResponse(
        long id,
        @Nullable String slug,
        String nodeId,
        String clientId,
        GitHubIntegrationOwner owner,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String externalUrl,
        String htmlUrl,
        Instant createdAt,
        Instant updatedAt,
        GitHubIntegrationPermissions permissions,
        List<String> events,
        @Nullable Integer installationsCount,
        String clientSecret,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String webhookSecret,
        String pem,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public GitHubCreateFromManifestResponse {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(clientId, "clientId");
        requireNonNull(owner, "owner");
        requireNonNull(name, "name");
        requireNonNull(externalUrl, "externalUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(permissions, "permissions");
        requireNonNull(events, "events");
        requireNonNull(clientSecret, "clientSecret");
        requireNonNull(pem, "pem");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientSecret}, {@code webhookSecret}, {@code pem} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateFromManifestResponse[id=" + id + ", slug=" + slug + ", nodeId=" + nodeId + ", clientId="
                + clientId + ", owner=" + owner + ", name=" + name + ", description=" + description + ", externalUrl="
                + externalUrl + ", htmlUrl=" + htmlUrl + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt
                + ", permissions=" + permissions + ", events=" + events + ", installationsCount=" + installationsCount
                + ", clientSecret=<redacted>, webhookSecret=<redacted>, pem=<redacted>, additionalProperties="
                + additionalProperties + "]";
    }
}
