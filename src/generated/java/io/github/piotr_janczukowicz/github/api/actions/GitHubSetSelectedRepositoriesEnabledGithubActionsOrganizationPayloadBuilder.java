package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder() {}

    public static GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder builder() {
        return new GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder();
    }

    public static GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder builder(final GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload from) {
        return new GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload build() {
        return new GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload(selectedRepositoryIds);
    }
}
