package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubServerStatisticsPackagesBuilder {

    private Boolean registryEnabled;
    private Boolean registryV2Enabled;
    private List<GitHubServerStatisticsPackagesEcosystem> ecosystems;

    private GitHubServerStatisticsPackagesBuilder() {}

    public static GitHubServerStatisticsPackagesBuilder builder() {
        return new GitHubServerStatisticsPackagesBuilder();
    }

    public static GitHubServerStatisticsPackagesBuilder builder(final GitHubServerStatisticsPackages from) {
        return new GitHubServerStatisticsPackagesBuilder()
                .registryEnabled(from.registryEnabled())
                .registryV2Enabled(from.registryV2Enabled())
                .ecosystems(from.ecosystems());
    }

    public GitHubServerStatisticsPackagesBuilder registryEnabled(final Boolean registryEnabled) {
        this.registryEnabled = registryEnabled;
        return this;
    }

    public GitHubServerStatisticsPackagesBuilder registryV2Enabled(final Boolean registryV2Enabled) {
        this.registryV2Enabled = registryV2Enabled;
        return this;
    }

    public GitHubServerStatisticsPackagesBuilder ecosystems(final List<GitHubServerStatisticsPackagesEcosystem> ecosystems) {
        this.ecosystems = ecosystems;
        return this;
    }

    public GitHubServerStatisticsPackages build() {
        return new GitHubServerStatisticsPackages(registryEnabled, registryV2Enabled, ecosystems);
    }
}
