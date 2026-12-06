package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder {

    private List<Long> selectedOrganizationIds;

    private GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder() {}

    public static GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder builder() {
        return new GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder();
    }

    public static GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder builder(final GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload from) {
        return new GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder()
                .selectedOrganizationIds(from.selectedOrganizationIds());
    }

    public GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayloadBuilder selectedOrganizationIds(final List<Long> selectedOrganizationIds) {
        this.selectedOrganizationIds = selectedOrganizationIds;
        return this;
    }

    public GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload build() {
        return new GitHubSetOrgAccessToSelfHostedRunnerGroupInEnterprisePayload(selectedOrganizationIds);
    }
}
