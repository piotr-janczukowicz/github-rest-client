package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder() {}

    public static GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder builder(final GitHubSetRepositoriesForSecretForAuthenticatedUserPayload from) {
        return new GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetRepositoriesForSecretForAuthenticatedUserPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetRepositoriesForSecretForAuthenticatedUserPayload build() {
        return new GitHubSetRepositoriesForSecretForAuthenticatedUserPayload(selectedRepositoryIds);
    }
}
