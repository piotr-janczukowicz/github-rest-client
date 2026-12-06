package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerGroupsEnterpriseBuilder {

    private long id;
    private String name;
    private String visibility;
    private boolean isDefault;
    private String selectedOrganizationsUrl;
    private String runnersUrl;
    private String hostedRunnersUrl;
    private String networkConfigurationId;
    private boolean allowsPublicRepositories;
    private Boolean workflowRestrictionsReadOnly;
    private Boolean restrictedToWorkflows;
    private List<String> selectedWorkflows;

    private GitHubRunnerGroupsEnterpriseBuilder() {}

    public static GitHubRunnerGroupsEnterpriseBuilder builder() {
        return new GitHubRunnerGroupsEnterpriseBuilder();
    }

    public static GitHubRunnerGroupsEnterpriseBuilder builder(final GitHubRunnerGroupsEnterprise from) {
        return new GitHubRunnerGroupsEnterpriseBuilder()
                .id(from.id())
                .name(from.name())
                .visibility(from.visibility())
                .isDefault(from.isDefault())
                .selectedOrganizationsUrl(from.selectedOrganizationsUrl())
                .runnersUrl(from.runnersUrl())
                .hostedRunnersUrl(from.hostedRunnersUrl())
                .networkConfigurationId(from.networkConfigurationId())
                .allowsPublicRepositories(from.allowsPublicRepositories())
                .workflowRestrictionsReadOnly(from.workflowRestrictionsReadOnly())
                .restrictedToWorkflows(from.restrictedToWorkflows())
                .selectedWorkflows(from.selectedWorkflows());
    }

    public GitHubRunnerGroupsEnterpriseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder isDefault(final boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder selectedOrganizationsUrl(final String selectedOrganizationsUrl) {
        this.selectedOrganizationsUrl = selectedOrganizationsUrl;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder runnersUrl(final String runnersUrl) {
        this.runnersUrl = runnersUrl;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder hostedRunnersUrl(final String hostedRunnersUrl) {
        this.hostedRunnersUrl = hostedRunnersUrl;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder networkConfigurationId(final String networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder allowsPublicRepositories(final boolean allowsPublicRepositories) {
        this.allowsPublicRepositories = allowsPublicRepositories;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder workflowRestrictionsReadOnly(final Boolean workflowRestrictionsReadOnly) {
        this.workflowRestrictionsReadOnly = workflowRestrictionsReadOnly;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder restrictedToWorkflows(final Boolean restrictedToWorkflows) {
        this.restrictedToWorkflows = restrictedToWorkflows;
        return this;
    }

    public GitHubRunnerGroupsEnterpriseBuilder selectedWorkflows(final List<String> selectedWorkflows) {
        this.selectedWorkflows = selectedWorkflows;
        return this;
    }

    public GitHubRunnerGroupsEnterprise build() {
        return new GitHubRunnerGroupsEnterprise(id, name, visibility, isDefault, selectedOrganizationsUrl, runnersUrl, hostedRunnersUrl, networkConfigurationId, allowsPublicRepositories, workflowRestrictionsReadOnly, restrictedToWorkflows, selectedWorkflows);
    }
}
