package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateInstallationPayloadBuilder {

    private String clientId;
    private GitHubCreateInstallationRepositorySelection repositorySelection;
    private List<String> repositories;

    private GitHubCreateInstallationPayloadBuilder() {}

    public static GitHubCreateInstallationPayloadBuilder builder() {
        return new GitHubCreateInstallationPayloadBuilder();
    }

    public static GitHubCreateInstallationPayloadBuilder builder(final GitHubCreateInstallationPayload from) {
        return new GitHubCreateInstallationPayloadBuilder()
                .clientId(from.clientId())
                .repositorySelection(from.repositorySelection())
                .repositories(from.repositories());
    }

    public GitHubCreateInstallationPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubCreateInstallationPayloadBuilder repositorySelection(final GitHubCreateInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubCreateInstallationPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubCreateInstallationPayload build() {
        return new GitHubCreateInstallationPayload(clientId, repositorySelection, repositories);
    }
}
