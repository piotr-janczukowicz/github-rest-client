package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningBypassRequestDataBuilder {

    private String secretType;
    private GitHubSecretScanningBypassRequestBypassReason bypassReason;
    private String path;
    private String branch;

    private GitHubSecretScanningBypassRequestDataBuilder() {}

    public static GitHubSecretScanningBypassRequestDataBuilder builder() {
        return new GitHubSecretScanningBypassRequestDataBuilder();
    }

    public static GitHubSecretScanningBypassRequestDataBuilder builder(final GitHubSecretScanningBypassRequestData from) {
        return new GitHubSecretScanningBypassRequestDataBuilder()
                .secretType(from.secretType())
                .bypassReason(from.bypassReason())
                .path(from.path())
                .branch(from.branch());
    }

    public GitHubSecretScanningBypassRequestDataBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataBuilder bypassReason(final GitHubSecretScanningBypassRequestBypassReason bypassReason) {
        this.bypassReason = bypassReason;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubSecretScanningBypassRequestData build() {
        return new GitHubSecretScanningBypassRequestData(secretType, bypassReason, path, branch);
    }
}
