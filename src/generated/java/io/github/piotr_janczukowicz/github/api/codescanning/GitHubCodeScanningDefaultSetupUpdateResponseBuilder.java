package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningDefaultSetupUpdateResponseBuilder {

    private Long runId;
    private String runUrl;

    private GitHubCodeScanningDefaultSetupUpdateResponseBuilder() {}

    public static GitHubCodeScanningDefaultSetupUpdateResponseBuilder builder() {
        return new GitHubCodeScanningDefaultSetupUpdateResponseBuilder();
    }

    public static GitHubCodeScanningDefaultSetupUpdateResponseBuilder builder(final GitHubCodeScanningDefaultSetupUpdateResponse from) {
        return new GitHubCodeScanningDefaultSetupUpdateResponseBuilder()
                .runId(from.runId())
                .runUrl(from.runUrl());
    }

    public GitHubCodeScanningDefaultSetupUpdateResponseBuilder runId(final Long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateResponseBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubCodeScanningDefaultSetupUpdateResponse build() {
        return new GitHubCodeScanningDefaultSetupUpdateResponse(runId, runUrl);
    }
}
