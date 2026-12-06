package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder() {}

    public static GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder builder() {
        return new GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder();
    }

    public static GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder builder(final GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload from) {
        return new GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload build() {
        return new GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload(selectedRepositoryIds);
    }
}
