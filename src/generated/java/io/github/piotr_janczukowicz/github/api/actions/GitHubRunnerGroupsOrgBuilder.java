package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupsOrgBuilder {

    private long id;
    private String name;
    private String visibility;
    private boolean isDefault;
    private String selectedRepositoriesUrl;
    private String runnersUrl;
    private String hostedRunnersUrl;
    private String networkConfigurationId;
    private boolean inherited;
    private Boolean inheritedAllowsPublicRepositories;
    private boolean allowsPublicRepositories;
    private Boolean workflowRestrictionsReadOnly;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;

    private GitHubRunnerGroupsOrgBuilder() {}

    public static GitHubRunnerGroupsOrgBuilder builder() {
        return new GitHubRunnerGroupsOrgBuilder();
    }

    public static GitHubRunnerGroupsOrgBuilder builder(final GitHubRunnerGroupsOrg from) {
        return new GitHubRunnerGroupsOrgBuilder()
                .id(from.id())
                .name(from.name())
                .visibility(from.visibility())
                .isDefault(from.isDefault())
                .selectedRepositoriesUrl(from.selectedRepositoriesUrl())
                .runnersUrl(from.runnersUrl())
                .hostedRunnersUrl(from.hostedRunnersUrl())
                .networkConfigurationId(from.networkConfigurationId())
                .inherited(from.inherited())
                .inheritedAllowsPublicRepositories(from.inheritedAllowsPublicRepositories())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .workflowRestrictionsReadOnly(from.workflowRestrictionsReadOnly())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows());
    }

    public GitHubRunnerGroupsOrgBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder selectedRepositoriesUrl(final String selectedRepositoriesUrl) {
        this.selectedRepositoriesUrl = selectedRepositoriesUrl;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder runnersUrl(final String runnersUrl) {
        this.runnersUrl = runnersUrl;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder hostedRunnersUrl(final String hostedRunnersUrl) {
        this.hostedRunnersUrl = hostedRunnersUrl;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder networkConfigurationId(final String networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder inherited(final boolean inherited) {
        this.inherited = inherited;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder inheritedAllowsPublicRepositories(final Boolean inheritedAllowsPublicRepositories) {
        this.inheritedAllowsPublicRepositories = inheritedAllowsPublicRepositories;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder allowsPublicRepositories(final boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder workflowRestrictionsReadOnly(final Boolean workflowRestrictionsReadOnly) {
        this.workflowRestrictionsReadOnly = workflowRestrictionsReadOnly;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubRunnerGroupsOrgBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubRunnerGroupsOrg build() {
        return new GitHubRunnerGroupsOrg(id, name, visibility, isDefault, selectedRepositoriesUrl, runnersUrl, hostedRunnersUrl, networkConfigurationId, inherited, inheritedAllowsPublicRepositories, allowsPublicRepositories, workflowRestrictionsReadOnly, restrictedToWorkflows, selectedWorkflows);
    }
}
