package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubPullRequestArtifact(
        long id,
        int number,
        String name,
        String type,
        String body,
        GitHubPullRequestArtifactCreator creator,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubPullRequestArtifactUpdatedByActor updatedByActor,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitOid,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt) {
    public GitHubPullRequestArtifact {
        requireNonNull(name, "name");
        requireNonNull(type, "type");
        requireNonNull(body, "body");
        requireNonNull(creator, "creator");
    }
}
