package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubPullRequestArtifactVersion(
        int version,
        String name,
        String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String commitOid,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubPullRequestArtifactVersionActor actor,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt) {
    public GitHubPullRequestArtifactVersion {
        requireNonNull(name, "name");
        requireNonNull(body, "body");
    }
}
