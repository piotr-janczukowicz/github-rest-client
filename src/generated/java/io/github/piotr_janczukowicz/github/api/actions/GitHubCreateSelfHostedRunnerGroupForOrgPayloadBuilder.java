package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder {

    private String name;
    private GitHubRunnerGroupVisibility visibility;
    private List<Long> selectedRepositoryIds;
    private List<Long> runners;
    private Boolean allowsPublicRepositories;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;
    private String networkConfigurationId;

    private GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder() {}

    public static GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder builder() {
        return new GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder();
    }

    public static GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder builder(final GitHubCreateSelfHostedRunnerGroupForOrgPayload from) {
        return new GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder()
                .name(from.name())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds())
                .runners(from.runners())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows())
                .networkConfigurationId(from.networkConfigurationId());
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder visibility(final GitHubRunnerGroupVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder runners(final List<Long> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder allowsPublicRepositories(final Boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayloadBuilder networkConfigurationId(final String networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubCreateSelfHostedRunnerGroupForOrgPayload build() {
        return new GitHubCreateSelfHostedRunnerGroupForOrgPayload(name, visibility, selectedRepositoryIds, runners, allowsPublicRepositories, restrictedToWorkflows, selectedWorkflows, networkConfigurationId);
    }
}
