package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelectedReposForOrgSecretPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetSelectedReposForOrgSecretPayloadBuilder() {}

    public static GitHubSetSelectedReposForOrgSecretPayloadBuilder builder() {
        return new GitHubSetSelectedReposForOrgSecretPayloadBuilder();
    }

    public static GitHubSetSelectedReposForOrgSecretPayloadBuilder builder(final GitHubSetSelectedReposForOrgSecretPayload from) {
        return new GitHubSetSelectedReposForOrgSecretPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetSelectedReposForOrgSecretPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetSelectedReposForOrgSecretPayload build() {
        return new GitHubSetSelectedReposForOrgSecretPayload(selectedRepositoryIds);
    }
}
