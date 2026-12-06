package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLiveMigrationDetailsCombinedStateBuilder {

    private String status;
    private String displayMessage;
    private boolean readyForCutover;
    private List<String> cutoverBlockers;
    private List<GitHubLiveMigrationDetailsCombinedStateRepository> repositories;
    private GitHubLiveMigrationDetailsCombinedStateTerminalFailure terminalFailure;

    private GitHubLiveMigrationDetailsCombinedStateBuilder() {}

    public static GitHubLiveMigrationDetailsCombinedStateBuilder builder() {
        return new GitHubLiveMigrationDetailsCombinedStateBuilder();
    }

    public static GitHubLiveMigrationDetailsCombinedStateBuilder builder(final GitHubLiveMigrationDetailsCombinedState from) {
        return new GitHubLiveMigrationDetailsCombinedStateBuilder()
                .status(from.status())
                .displayMessage(from.displayMessage())
                .readyForCutover(from.readyForCutover())
                .cutoverBlockers(from.cutoverBlockers())
                .repositories(from.repositories())
                .terminalFailure(from.terminalFailure());
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder displayMessage(final String displayMessage) {
        this.displayMessage = displayMessage;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder readyForCutover(final boolean readyForCutover) {
        this.readyForCutover = readyForCutover;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder cutoverBlockers(final List<String> cutoverBlockers) {
        this.cutoverBlockers = cutoverBlockers;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder repositories(final List<GitHubLiveMigrationDetailsCombinedStateRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateBuilder terminalFailure(final GitHubLiveMigrationDetailsCombinedStateTerminalFailure terminalFailure) {
        this.terminalFailure = terminalFailure;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedState build() {
        return new GitHubLiveMigrationDetailsCombinedState(status, displayMessage, readyForCutover, cutoverBlockers, repositories, terminalFailure);
    }
}
