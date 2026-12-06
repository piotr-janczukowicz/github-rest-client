package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder {

    private String repositoryNwo;
    private String phase;
    private String displayStatus;

    private GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder() {}

    public static GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder builder() {
        return new GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder();
    }

    public static GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder builder(final GitHubLiveMigrationDetailsCombinedStateRepository from) {
        return new GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder()
                .repositoryNwo(from.repositoryNwo())
                .phase(from.phase())
                .displayStatus(from.displayStatus());
    }

    public GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder repositoryNwo(final String repositoryNwo) {
        this.repositoryNwo = repositoryNwo;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder phase(final String phase) {
        this.phase = phase;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateRepositoryBuilder displayStatus(final String displayStatus) {
        this.displayStatus = displayStatus;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateRepository build() {
        return new GitHubLiveMigrationDetailsCombinedStateRepository(repositoryNwo, phase, displayStatus);
    }
}
