package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttestationBuilder {

    private Long repositoryId;
    private String bundleUrl;
    private String initiator;

    private GitHubAttestationBuilder() {}

    public static GitHubAttestationBuilder builder() {
        return new GitHubAttestationBuilder();
    }

    public static GitHubAttestationBuilder builder(final GitHubAttestation from) {
        return new GitHubAttestationBuilder()
                .repositoryId(from.repositoryId())
                .bundleUrl(from.bundleUrl())
                .initiator(from.initiator());
    }

    public GitHubAttestationBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubAttestationBuilder bundleUrl(final String bundleUrl) {
        this.bundleUrl = bundleUrl;
        return this;
    }

    public GitHubAttestationBuilder initiator(final String initiator) {
        this.initiator = initiator;
        return this;
    }

    public GitHubAttestation build() {
        return new GitHubAttestation(repositoryId, bundleUrl, initiator);
    }
}
