package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningBypassRequestRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubSecretScanningBypassRequestRepositoryBuilder() {}

    public static GitHubSecretScanningBypassRequestRepositoryBuilder builder() {
        return new GitHubSecretScanningBypassRequestRepositoryBuilder();
    }

    public static GitHubSecretScanningBypassRequestRepositoryBuilder builder(final GitHubSecretScanningBypassRequestRepository from) {
        return new GitHubSecretScanningBypassRequestRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubSecretScanningBypassRequestRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningBypassRequestRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningBypassRequestRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubSecretScanningBypassRequestRepository build() {
        return new GitHubSecretScanningBypassRequestRepository(id, name, fullName);
    }
}
