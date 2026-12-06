package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDismissalRequestRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubSecretScanningDismissalRequestRepositoryBuilder() {}

    public static GitHubSecretScanningDismissalRequestRepositoryBuilder builder() {
        return new GitHubSecretScanningDismissalRequestRepositoryBuilder();
    }

    public static GitHubSecretScanningDismissalRequestRepositoryBuilder builder(final GitHubSecretScanningDismissalRequestRepository from) {
        return new GitHubSecretScanningDismissalRequestRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubSecretScanningDismissalRequestRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningDismissalRequestRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSecretScanningDismissalRequestRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubSecretScanningDismissalRequestRepository build() {
        return new GitHubSecretScanningDismissalRequestRepository(id, name, fullName);
    }
}
