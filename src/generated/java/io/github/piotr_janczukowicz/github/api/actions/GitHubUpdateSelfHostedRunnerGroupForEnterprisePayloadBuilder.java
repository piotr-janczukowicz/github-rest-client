package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder {

    private String name;
    private GitHubRunnerGroupVisibilityForEnterprise visibility;
    private Boolean allowsPublicRepositories;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;
    private OptionalNull<String> networkConfigurationId;

    private GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder() {}

    public static GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder builder() {
        return new GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder();
    }

    public static GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder builder(final GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload from) {
        return new GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder()
                .name(from.name())
                .visibility(from.visibility())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows())
                .networkConfigurationId(from.networkConfigurationId());
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder visibility(final GitHubRunnerGroupVisibilityForEnterprise visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder allowsPublicRepositories(final Boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayloadBuilder networkConfigurationId(final OptionalNull<String> networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload build() {
        return new GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload(name, visibility, allowsPublicRepositories, restrictedToWorkflows, selectedWorkflows, networkConfigurationId);
    }
}
