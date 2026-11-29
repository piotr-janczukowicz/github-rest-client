package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProject(
        long id,
        String nodeId,
        GitHubSimpleUser owner,
        GitHubSimpleUser creator,
        String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonProperty("public") boolean isPublic,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        Instant createdAt,
        Instant updatedAt,
        int number,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String shortDescription,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant deletedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser deletedBy,
        @Nullable GitHubProjectState state,
        @Nullable GitHubProjectStatusUpdate latestStatusUpdate,
        @Nullable Boolean isTemplate) {
    public GitHubProject {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(owner, "owner");
        requireNonNull(creator, "creator");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
