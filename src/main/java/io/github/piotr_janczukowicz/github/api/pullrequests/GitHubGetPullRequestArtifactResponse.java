package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestArtifactVersion;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubGetPullRequestArtifactResponse(
        GitHubPullRequestArtifact artifact, List<GitHubPullRequestArtifactVersion> versions, boolean hasNextPage) {
    public GitHubGetPullRequestArtifactResponse {
        requireNonNull(artifact, "artifact");
        requireNonNull(versions, "versions");
    }
}
