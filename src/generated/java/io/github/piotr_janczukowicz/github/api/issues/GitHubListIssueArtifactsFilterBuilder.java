package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListIssueArtifactsFilterBuilder {

    private GitHubListIssueArtifactsType type;

    private GitHubListIssueArtifactsFilterBuilder() {}

    public static GitHubListIssueArtifactsFilterBuilder builder() {
        return new GitHubListIssueArtifactsFilterBuilder();
    }

    public static GitHubListIssueArtifactsFilterBuilder builder(final GitHubListIssueArtifactsFilter from) {
        return new GitHubListIssueArtifactsFilterBuilder()
                .type(from.type());
    }

    public GitHubListIssueArtifactsFilterBuilder type(final GitHubListIssueArtifactsType type) {
        this.type = type;
        return this;
    }

    public GitHubListIssueArtifactsFilter build() {
        return new GitHubListIssueArtifactsFilter(type);
    }
}
