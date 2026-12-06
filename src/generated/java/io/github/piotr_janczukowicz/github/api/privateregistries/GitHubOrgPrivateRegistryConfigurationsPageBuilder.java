package io.github.piotr_janczukowicz.github.api.privateregistries;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrgPrivateRegistryConfigurationsPageBuilder {

    private int totalCount;
    private List<GitHubOrgPrivateRegistryConfiguration> configurations;

    private GitHubOrgPrivateRegistryConfigurationsPageBuilder() {}

    public static GitHubOrgPrivateRegistryConfigurationsPageBuilder builder() {
        return new GitHubOrgPrivateRegistryConfigurationsPageBuilder();
    }

    public static GitHubOrgPrivateRegistryConfigurationsPageBuilder builder(final GitHubOrgPrivateRegistryConfigurationsPage from) {
        return new GitHubOrgPrivateRegistryConfigurationsPageBuilder()
                .totalCount(from.totalCount())
                .configurations(from.configurations());
    }

    public GitHubOrgPrivateRegistryConfigurationsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationsPageBuilder configurations(final List<GitHubOrgPrivateRegistryConfiguration> configurations) {
        this.configurations = configurations;
        return this;
    }

    public GitHubOrgPrivateRegistryConfigurationsPage build() {
        return new GitHubOrgPrivateRegistryConfigurationsPage(totalCount, configurations);
    }
}
