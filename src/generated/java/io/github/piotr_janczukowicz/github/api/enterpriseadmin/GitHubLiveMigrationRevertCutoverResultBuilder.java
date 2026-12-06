package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationRevertCutoverResultBuilder {

    private boolean success;
    private boolean unarchivedSourceRepository;
    private boolean inProgressCutoverTerminated;
    private boolean inProgressMigrationTerminated;

    private GitHubLiveMigrationRevertCutoverResultBuilder() {}

    public static GitHubLiveMigrationRevertCutoverResultBuilder builder() {
        return new GitHubLiveMigrationRevertCutoverResultBuilder();
    }

    public static GitHubLiveMigrationRevertCutoverResultBuilder builder(final GitHubLiveMigrationRevertCutoverResult from) {
        return new GitHubLiveMigrationRevertCutoverResultBuilder()
                .success(from.success())
                .unarchivedSourceRepository(from.unarchivedSourceRepository())
                .inProgressCutoverTerminated(from.inProgressCutoverTerminated())
                .inProgressMigrationTerminated(from.inProgressMigrationTerminated());
    }

    public GitHubLiveMigrationRevertCutoverResultBuilder success(final boolean success) {
        this.success = success;
        return this;
    }

    public GitHubLiveMigrationRevertCutoverResultBuilder unarchivedSourceRepository(final boolean unarchivedSourceRepository) {
        this.unarchivedSourceRepository = unarchivedSourceRepository;
        return this;
    }

    public GitHubLiveMigrationRevertCutoverResultBuilder inProgressCutoverTerminated(final boolean inProgressCutoverTerminated) {
        this.inProgressCutoverTerminated = inProgressCutoverTerminated;
        return this;
    }

    public GitHubLiveMigrationRevertCutoverResultBuilder inProgressMigrationTerminated(final boolean inProgressMigrationTerminated) {
        this.inProgressMigrationTerminated = inProgressMigrationTerminated;
        return this;
    }

    public GitHubLiveMigrationRevertCutoverResult build() {
        return new GitHubLiveMigrationRevertCutoverResult(success, unarchivedSourceRepository, inProgressCutoverTerminated, inProgressMigrationTerminated);
    }
}
