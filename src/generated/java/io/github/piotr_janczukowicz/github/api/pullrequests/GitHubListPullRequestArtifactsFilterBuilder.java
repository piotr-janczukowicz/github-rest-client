package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPullRequestArtifactsFilterBuilder {

    private String commitOid;

    private GitHubListPullRequestArtifactsFilterBuilder() {}

    public static GitHubListPullRequestArtifactsFilterBuilder builder() {
        return new GitHubListPullRequestArtifactsFilterBuilder();
    }

    public static GitHubListPullRequestArtifactsFilterBuilder builder(final GitHubListPullRequestArtifactsFilter from) {
        return new GitHubListPullRequestArtifactsFilterBuilder()
                .commitOid(from.commitOid());
    }

    public GitHubListPullRequestArtifactsFilterBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubListPullRequestArtifactsFilter build() {
        return new GitHubListPullRequestArtifactsFilter(commitOid);
    }
}
