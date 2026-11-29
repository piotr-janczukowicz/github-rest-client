package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateForAuthenticatedUserPullRequestPayload(
        GitHubCodespacePullRequest pullRequest,
        @Nullable String location,
        @Nullable GitHubCodespaceGeo geo,
        @Nullable String machine,
        @Nullable String devcontainerPath,
        @Nullable String workingDirectory,
        @Nullable Integer idleTimeoutMinutes)
        implements GitHubCreateForAuthenticatedUserPayload {
    public GitHubCreateForAuthenticatedUserPullRequestPayload {
        requireNonNull(pullRequest, "pullRequest");
    }
}
