package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeQualitySetupUpdateResponseBuilder {

    private Long runId;
    private String runUrl;

    private GitHubCodeQualitySetupUpdateResponseBuilder() {}

    public static GitHubCodeQualitySetupUpdateResponseBuilder builder() {
        return new GitHubCodeQualitySetupUpdateResponseBuilder();
    }

    public static GitHubCodeQualitySetupUpdateResponseBuilder builder(final GitHubCodeQualitySetupUpdateResponse from) {
        return new GitHubCodeQualitySetupUpdateResponseBuilder()
                .runId(from.runId())
                .runUrl(from.runUrl());
    }

    public GitHubCodeQualitySetupUpdateResponseBuilder runId(final Long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubCodeQualitySetupUpdateResponseBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubCodeQualitySetupUpdateResponse build() {
        return new GitHubCodeQualitySetupUpdateResponse(runId, runUrl);
    }
}
