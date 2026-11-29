package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubIssueArtifact(
        long id,
        @Nullable String htmlUrl,
        int number,
        String type,
        String name,
        String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String bodyHtml,
        String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueArtifactCreator creator,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueArtifactUpdatedByActor updatedByActor,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt)
        implements GitHubGetIssueArtifactResponse {
    public GitHubIssueArtifact {
        requireNonNull(type, "type");
        requireNonNull(name, "name");
        requireNonNull(body, "body");
        requireNonNull(description, "description");
    }
}
