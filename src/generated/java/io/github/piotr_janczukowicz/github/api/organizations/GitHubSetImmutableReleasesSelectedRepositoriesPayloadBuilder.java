package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder() {}

    public static GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder builder() {
        return new GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder();
    }

    public static GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder builder(final GitHubSetImmutableReleasesSelectedRepositoriesPayload from) {
        return new GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetImmutableReleasesSelectedRepositoriesPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetImmutableReleasesSelectedRepositoriesPayload build() {
        return new GitHubSetImmutableReleasesSelectedRepositoriesPayload(selectedRepositoryIds);
    }
}
