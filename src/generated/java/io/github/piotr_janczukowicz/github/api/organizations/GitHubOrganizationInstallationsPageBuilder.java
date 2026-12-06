package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import java.util.List;

@Generated
public final class GitHubOrganizationInstallationsPageBuilder {

    private int totalCount;
    private List<GitHubInstallation> installations;

    private GitHubOrganizationInstallationsPageBuilder() {}

    public static GitHubOrganizationInstallationsPageBuilder builder() {
        return new GitHubOrganizationInstallationsPageBuilder();
    }

    public static GitHubOrganizationInstallationsPageBuilder builder(final GitHubOrganizationInstallationsPage from) {
        return new GitHubOrganizationInstallationsPageBuilder()
                .totalCount(from.totalCount())
                .installations(from.installations());
    }

    public GitHubOrganizationInstallationsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrganizationInstallationsPageBuilder installations(final List<GitHubInstallation> installations) {
        this.installations = installations;
        return this;
    }

    public GitHubOrganizationInstallationsPage build() {
        return new GitHubOrganizationInstallationsPage(totalCount, installations);
    }
}
