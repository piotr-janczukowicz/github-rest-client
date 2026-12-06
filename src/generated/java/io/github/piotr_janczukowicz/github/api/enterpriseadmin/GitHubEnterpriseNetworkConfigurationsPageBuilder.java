package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkConfiguration;
import java.util.List;

@Generated
public final class GitHubEnterpriseNetworkConfigurationsPageBuilder {

    private int totalCount;
    private List<GitHubNetworkConfiguration> networkConfigurations;

    private GitHubEnterpriseNetworkConfigurationsPageBuilder() {}

    public static GitHubEnterpriseNetworkConfigurationsPageBuilder builder() {
        return new GitHubEnterpriseNetworkConfigurationsPageBuilder();
    }

    public static GitHubEnterpriseNetworkConfigurationsPageBuilder builder(final GitHubEnterpriseNetworkConfigurationsPage from) {
        return new GitHubEnterpriseNetworkConfigurationsPageBuilder()
                .totalCount(from.totalCount())
                .networkConfigurations(from.networkConfigurations());
    }

    public GitHubEnterpriseNetworkConfigurationsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubEnterpriseNetworkConfigurationsPageBuilder networkConfigurations(final List<GitHubNetworkConfiguration> networkConfigurations) {
        this.networkConfigurations = networkConfigurations;
        return this;
    }

    public GitHubEnterpriseNetworkConfigurationsPage build() {
        return new GitHubEnterpriseNetworkConfigurationsPage(totalCount, networkConfigurations);
    }
}
