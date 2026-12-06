package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecurityAndAnalysisStatusBuilder {

    private GitHubSecurityAndAnalysisEnablement status;

    private GitHubSecurityAndAnalysisStatusBuilder() {}

    public static GitHubSecurityAndAnalysisStatusBuilder builder() {
        return new GitHubSecurityAndAnalysisStatusBuilder();
    }

    public static GitHubSecurityAndAnalysisStatusBuilder builder(final GitHubSecurityAndAnalysisStatus from) {
        return new GitHubSecurityAndAnalysisStatusBuilder()
                .status(from.status());
    }

    public GitHubSecurityAndAnalysisStatusBuilder status(final GitHubSecurityAndAnalysisEnablement status) {
        this.status = status;
        return this;
    }

    public GitHubSecurityAndAnalysisStatus build() {
        return new GitHubSecurityAndAnalysisStatus(status);
    }
}
