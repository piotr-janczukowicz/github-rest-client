package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder {

    private String name;
    private GitHubRunnerGroupVisibilityForEnterprise visibility;
    private List<Long> selectedOrganizationIds;
    private List<Long> runners;
    private Boolean allowsPublicRepositories;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;
    private String networkConfigurationId;

    private GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder() {}

    public static GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder builder() {
        return new GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder();
    }

    public static GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder builder(final GitHubCreateSelfHostedRunnerGroupForEnterprisePayload from) {
        return new GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder()
                .name(from.name())
                .visibility(from.visibility())
                .selectedOrganizationIds(from.selectedOrganizationIds())
                .runners(from.runners())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows())
                .networkConfigurationId(from.networkConfigurationId());
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder visibility(final GitHubRunnerGroupVisibilityForEnterprise visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder selectedOrganizationIds(final List<Long> selectedOrganizationIds) {
        this.selectedOrganizationIds = selectedOrganizationIds;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder runners(final List<Long> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder allowsPublicRepositories(final Boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayloadBuilder networkConfigurationId(final String networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayload build() {
        return new GitHubCreateSelfHostedRunnerGroupForEnterprisePayload(name, visibility, selectedOrganizationIds, runners, allowsPublicRepositories, restrictedToWorkflows, selectedWorkflows, networkConfigurationId);
    }
}
