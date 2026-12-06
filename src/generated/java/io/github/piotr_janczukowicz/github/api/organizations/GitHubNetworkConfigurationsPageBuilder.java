package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkConfiguration;
import java.util.List;

@Generated
public final class GitHubNetworkConfigurationsPageBuilder {

    private int totalCount;
    private List<GitHubNetworkConfiguration> networkConfigurations;

    private GitHubNetworkConfigurationsPageBuilder() {}

    public static GitHubNetworkConfigurationsPageBuilder builder() {
        return new GitHubNetworkConfigurationsPageBuilder();
    }

    public static GitHubNetworkConfigurationsPageBuilder builder(final GitHubNetworkConfigurationsPage from) {
        return new GitHubNetworkConfigurationsPageBuilder()
                .totalCount(from.totalCount())
                .networkConfigurations(from.networkConfigurations());
    }

    public GitHubNetworkConfigurationsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubNetworkConfigurationsPageBuilder networkConfigurations(final List<GitHubNetworkConfiguration> networkConfigurations) {
        this.networkConfigurations = networkConfigurations;
        return this;
    }

    public GitHubNetworkConfigurationsPage build() {
        return new GitHubNetworkConfigurationsPage(totalCount, networkConfigurations);
    }
}
