package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertDismissalRequestRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubCodeScanningAlertDismissalRequestRepositoryBuilder() {}

    public static GitHubCodeScanningAlertDismissalRequestRepositoryBuilder builder() {
        return new GitHubCodeScanningAlertDismissalRequestRepositoryBuilder();
    }

    public static GitHubCodeScanningAlertDismissalRequestRepositoryBuilder builder(final GitHubCodeScanningAlertDismissalRequestRepository from) {
        return new GitHubCodeScanningAlertDismissalRequestRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubCodeScanningAlertDismissalRequestRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestRepository build() {
        return new GitHubCodeScanningAlertDismissalRequestRepository(id, name, fullName);
    }
}
