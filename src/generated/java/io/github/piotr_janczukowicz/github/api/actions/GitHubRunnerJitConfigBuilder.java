package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRunnerJitConfigBuilder {

    private GitHubRunner runner;
    private String encodedJitConfig;

    private GitHubRunnerJitConfigBuilder() {}

    public static GitHubRunnerJitConfigBuilder builder() {
        return new GitHubRunnerJitConfigBuilder();
    }

    public static GitHubRunnerJitConfigBuilder builder(final GitHubRunnerJitConfig from) {
        return new GitHubRunnerJitConfigBuilder()
                .runner(from.runner())
                .encodedJitConfig(from.encodedJitConfig());
    }

    public GitHubRunnerJitConfigBuilder runner(final GitHubRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitHubRunnerJitConfigBuilder encodedJitConfig(final String encodedJitConfig) {
        this.encodedJitConfig = encodedJitConfig;
        return this;
    }

    public GitHubRunnerJitConfig build() {
        return new GitHubRunnerJitConfig(runner, encodedJitConfig);
    }
}
