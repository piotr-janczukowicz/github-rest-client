package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsBuilder {

    private GitHubLiveMigrationDetailsMigration migration;
    private GitHubLiveMigrationDetailsTargetState targetState;
    private GitHubLiveMigrationDetailsCombinedState combinedState;
    private List<GitHubLiveMigrationDetailsMessage> messages;

    private GitHubLiveMigrationDetailsBuilder() {}

    public static GitHubLiveMigrationDetailsBuilder builder() {
        return new GitHubLiveMigrationDetailsBuilder();
    }

    public static GitHubLiveMigrationDetailsBuilder builder(final GitHubLiveMigrationDetails from) {
        return new GitHubLiveMigrationDetailsBuilder()
                .migration(from.migration())
                .targetState(from.targetState())
                .combinedState(from.combinedState())
                .messages(from.messages());
    }

    public GitHubLiveMigrationDetailsBuilder migration(final GitHubLiveMigrationDetailsMigration migration) {
        this.migration = migration;
        return this;
    }

    public GitHubLiveMigrationDetailsBuilder targetState(final GitHubLiveMigrationDetailsTargetState targetState) {
        this.targetState = targetState;
        return this;
    }

    public GitHubLiveMigrationDetailsBuilder combinedState(final GitHubLiveMigrationDetailsCombinedState combinedState) {
        this.combinedState = combinedState;
        return this;
    }

    public GitHubLiveMigrationDetailsBuilder messages(final List<GitHubLiveMigrationDetailsMessage> messages) {
        this.messages = messages;
        return this;
    }

    public GitHubLiveMigrationDetails build() {
        return new GitHubLiveMigrationDetails(migration, targetState, combinedState, messages);
    }
}
