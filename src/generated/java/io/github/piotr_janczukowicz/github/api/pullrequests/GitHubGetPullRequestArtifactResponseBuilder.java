package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestArtifactVersion;
import java.util.List;

@Generated
public final class GitHubGetPullRequestArtifactResponseBuilder {

    private GitHubPullRequestArtifact artifact;
    private List<GitHubPullRequestArtifactVersion> versions;
    private boolean hasNextPage;

    private GitHubGetPullRequestArtifactResponseBuilder() {}

    public static GitHubGetPullRequestArtifactResponseBuilder builder() {
        return new GitHubGetPullRequestArtifactResponseBuilder();
    }

    public static GitHubGetPullRequestArtifactResponseBuilder builder(final GitHubGetPullRequestArtifactResponse from) {
        return new GitHubGetPullRequestArtifactResponseBuilder()
                .artifact(from.artifact())
                .versions(from.versions())
                .hasNextPage(from.hasNextPage());
    }

    public GitHubGetPullRequestArtifactResponseBuilder artifact(final GitHubPullRequestArtifact artifact) {
        this.artifact = artifact;
        return this;
    }

    public GitHubGetPullRequestArtifactResponseBuilder versions(final List<GitHubPullRequestArtifactVersion> versions) {
        this.versions = versions;
        return this;
    }

    public GitHubGetPullRequestArtifactResponseBuilder hasNextPage(final boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetPullRequestArtifactResponse build() {
        return new GitHubGetPullRequestArtifactResponse(artifact, versions, hasNextPage);
    }
}
