package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetImmutableReleasesSettingsPayloadBuilder {

    private GitHubImmutableReleasesEnforcedRepositories enforcedRepositories;
    private List<Long> selectedRepositoryIds;

    private GitHubSetImmutableReleasesSettingsPayloadBuilder() {}

    public static GitHubSetImmutableReleasesSettingsPayloadBuilder builder() {
        return new GitHubSetImmutableReleasesSettingsPayloadBuilder();
    }

    public static GitHubSetImmutableReleasesSettingsPayloadBuilder builder(final GitHubSetImmutableReleasesSettingsPayload from) {
        return new GitHubSetImmutableReleasesSettingsPayloadBuilder()
                .enforcedRepositories(from.enforcedRepositories())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetImmutableReleasesSettingsPayloadBuilder enforcedRepositories(final GitHubImmutableReleasesEnforcedRepositories enforcedRepositories) {
        this.enforcedRepositories = enforcedRepositories;
        return this;
    }

    public GitHubSetImmutableReleasesSettingsPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetImmutableReleasesSettingsPayload build() {
        return new GitHubSetImmutableReleasesSettingsPayload(enforcedRepositories, selectedRepositoryIds);
    }
}
