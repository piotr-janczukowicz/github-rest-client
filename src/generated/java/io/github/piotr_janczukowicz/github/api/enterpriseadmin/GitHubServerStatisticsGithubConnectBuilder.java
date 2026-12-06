package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubServerStatisticsGithubConnectBuilder {

    private List<String> featuresEnabled;

    private GitHubServerStatisticsGithubConnectBuilder() {}

    public static GitHubServerStatisticsGithubConnectBuilder builder() {
        return new GitHubServerStatisticsGithubConnectBuilder();
    }

    public static GitHubServerStatisticsGithubConnectBuilder builder(final GitHubServerStatisticsGithubConnect from) {
        return new GitHubServerStatisticsGithubConnectBuilder()
                .featuresEnabled(from.featuresEnabled());
    }

    public GitHubServerStatisticsGithubConnectBuilder featuresEnabled(final List<String> featuresEnabled) {
        this.featuresEnabled = featuresEnabled;
        return this;
    }

    public GitHubServerStatisticsGithubConnect build() {
        return new GitHubServerStatisticsGithubConnect(featuresEnabled);
    }
}
