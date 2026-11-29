package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubMetricsApi {

    private final LazyValue<GitHubMetricsCommunityApi> community;
    private final LazyValue<GitHubMetricsStatisticsApi> statistics;
    private final LazyValue<GitHubMetricsTrafficApi> traffic;

    public GitHubMetricsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.community = new LazyValue<>(() -> new GitHubMetricsCommunityApi(caller));
        this.statistics = new LazyValue<>(() -> new GitHubMetricsStatisticsApi(caller));
        this.traffic = new LazyValue<>(() -> new GitHubMetricsTrafficApi(caller));
    }

    public GitHubMetricsCommunityApi community() {
        return community.get();
    }

    public GitHubMetricsStatisticsApi statistics() {
        return statistics.get();
    }

    public GitHubMetricsTrafficApi traffic() {
        return traffic.get();
    }
}
