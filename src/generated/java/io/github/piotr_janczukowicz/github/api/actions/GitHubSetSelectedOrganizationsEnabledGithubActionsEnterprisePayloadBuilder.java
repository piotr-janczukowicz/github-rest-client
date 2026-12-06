package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder {

    private List<Long> selectedOrganizationIds;

    private GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder() {}

    public static GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder builder() {
        return new GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder();
    }

    public static GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder builder(final GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload from) {
        return new GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder()
                .selectedOrganizationIds(from.selectedOrganizationIds());
    }

    public GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayloadBuilder selectedOrganizationIds(final List<Long> selectedOrganizationIds) {
        this.selectedOrganizationIds = selectedOrganizationIds;
        return this;
    }

    public GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload build() {
        return new GitHubSetSelectedOrganizationsEnabledGithubActionsEnterprisePayload(selectedOrganizationIds);
    }
}
