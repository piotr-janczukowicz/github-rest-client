package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubChangeRepositoryAccessSelectionPayloadBuilder {

    private GitHubChangeRepositoryAccessSelection repositorySelection;
    private List<String> repositories;

    private GitHubChangeRepositoryAccessSelectionPayloadBuilder() {}

    public static GitHubChangeRepositoryAccessSelectionPayloadBuilder builder() {
        return new GitHubChangeRepositoryAccessSelectionPayloadBuilder();
    }

    public static GitHubChangeRepositoryAccessSelectionPayloadBuilder builder(final GitHubChangeRepositoryAccessSelectionPayload from) {
        return new GitHubChangeRepositoryAccessSelectionPayloadBuilder()
                .repositorySelection(from.repositorySelection())
                .repositories(from.repositories());
    }

    public GitHubChangeRepositoryAccessSelectionPayloadBuilder repositorySelection(final GitHubChangeRepositoryAccessSelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubChangeRepositoryAccessSelectionPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubChangeRepositoryAccessSelectionPayload build() {
        return new GitHubChangeRepositoryAccessSelectionPayload(repositorySelection, repositories);
    }
}
