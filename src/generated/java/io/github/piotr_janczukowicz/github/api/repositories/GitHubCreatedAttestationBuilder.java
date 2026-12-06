package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatedAttestationBuilder {

    private Long id;

    private GitHubCreatedAttestationBuilder() {}

    public static GitHubCreatedAttestationBuilder builder() {
        return new GitHubCreatedAttestationBuilder();
    }

    public static GitHubCreatedAttestationBuilder builder(final GitHubCreatedAttestation from) {
        return new GitHubCreatedAttestationBuilder()
                .id(from.id());
    }

    public GitHubCreatedAttestationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreatedAttestation build() {
        return new GitHubCreatedAttestation(id);
    }
}
