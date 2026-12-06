package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import java.util.List;

@Generated
public final class GitHubRunnerGroupOrganizationsForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubOrganizationSimple> organizations;

    private GitHubRunnerGroupOrganizationsForEnterpriseBuilder() {}

    public static GitHubRunnerGroupOrganizationsForEnterpriseBuilder builder() {
        return new GitHubRunnerGroupOrganizationsForEnterpriseBuilder();
    }

    public static GitHubRunnerGroupOrganizationsForEnterpriseBuilder builder(final GitHubRunnerGroupOrganizationsForEnterprise from) {
        return new GitHubRunnerGroupOrganizationsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .organizations(from.organizations());
    }

    public GitHubRunnerGroupOrganizationsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupOrganizationsForEnterpriseBuilder organizations(final List<GitHubOrganizationSimple> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubRunnerGroupOrganizationsForEnterprise build() {
        return new GitHubRunnerGroupOrganizationsForEnterprise(totalCount, organizations);
    }
}
