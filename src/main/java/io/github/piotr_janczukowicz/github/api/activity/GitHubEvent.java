package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubEvent(
        String id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String type,
        GitHubActor actor,
        GitHubEventRepo repo,
        @Nullable GitHubActor org,

        @JsonTypeInfo(
                use = JsonTypeInfo.Id.NAME,
                include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
                property = "type",
                defaultImpl = GitHubEventPayloadUnknown.class)
        GitHubEventPayload payload,

        @JsonProperty("public") boolean isPublic,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt) {
    public GitHubEvent {
        requireNonNull(id, "id");
        requireNonNull(actor, "actor");
        requireNonNull(repo, "repo");
        requireNonNull(payload, "payload");
    }
}
