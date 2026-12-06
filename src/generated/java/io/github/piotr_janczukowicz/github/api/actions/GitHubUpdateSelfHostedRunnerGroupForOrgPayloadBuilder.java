package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder {

    private String name;
    private GitHubRunnerGroupVisibility visibility;
    private Boolean allowsPublicRepositories;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;
    private OptionalNull<String> networkConfigurationId;

    private GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder() {}

    public static GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder builder() {
        return new GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder();
    }

    public static GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder builder(final GitHubUpdateSelfHostedRunnerGroupForOrgPayload from) {
        return new GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder()
                .name(from.name())
                .visibility(from.visibility())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows())
                .networkConfigurationId(from.networkConfigurationId());
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder visibility(final GitHubRunnerGroupVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder allowsPublicRepositories(final Boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayloadBuilder networkConfigurationId(final OptionalNull<String> networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubUpdateSelfHostedRunnerGroupForOrgPayload build() {
        return new GitHubUpdateSelfHostedRunnerGroupForOrgPayload(name, visibility, allowsPublicRepositories, restrictedToWorkflows, selectedWorkflows, networkConfigurationId);
    }
}
