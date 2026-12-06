package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateBuilder {

    private String status;
    private Instant lastUpdated;
    private boolean targetUnavailable;
    private List<GitHubLiveMigrationDetailsTargetStateRepositorySummary> repositorySummaries;
    private List<GitHubLiveMigrationDetailsTargetStateRepositoryProgress> repositoryProgress;
    private GitHubLiveMigrationDetailsTargetStateTerminalFailure terminalFailure;

    private GitHubLiveMigrationDetailsTargetStateBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateBuilder builder(final GitHubLiveMigrationDetailsTargetState from) {
        return new GitHubLiveMigrationDetailsTargetStateBuilder()
                .status(from.status())
                .lastUpdated(from.lastUpdated())
                .targetUnavailable(from.targetUnavailable())
                .repositorySummaries(from.repositorySummaries())
                .repositoryProgress(from.repositoryProgress())
                .terminalFailure(from.terminalFailure());
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder lastUpdated(final Instant lastUpdated) {
        this.lastUpdated = lastUpdated;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder targetUnavailable(final boolean targetUnavailable) {
        this.targetUnavailable = targetUnavailable;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder repositorySummaries(final List<GitHubLiveMigrationDetailsTargetStateRepositorySummary> repositorySummaries) {
        this.repositorySummaries = repositorySummaries;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder repositoryProgress(final List<GitHubLiveMigrationDetailsTargetStateRepositoryProgress> repositoryProgress) {
        this.repositoryProgress = repositoryProgress;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateBuilder terminalFailure(final GitHubLiveMigrationDetailsTargetStateTerminalFailure terminalFailure) {
        this.terminalFailure = terminalFailure;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetState build() {
        return new GitHubLiveMigrationDetailsTargetState(status, lastUpdated, targetUnavailable, repositorySummaries, repositoryProgress, terminalFailure);
    }
}
