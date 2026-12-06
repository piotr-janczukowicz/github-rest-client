package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRunnerJitConfigForEnterpriseBuilder {

    private GitHubRunner runner;
    private String encodedJitConfig;

    private GitHubRunnerJitConfigForEnterpriseBuilder() {}

    public static GitHubRunnerJitConfigForEnterpriseBuilder builder() {
        return new GitHubRunnerJitConfigForEnterpriseBuilder();
    }

    public static GitHubRunnerJitConfigForEnterpriseBuilder builder(final GitHubRunnerJitConfigForEnterprise from) {
        return new GitHubRunnerJitConfigForEnterpriseBuilder()
                .runner(from.runner())
                .encodedJitConfig(from.encodedJitConfig());
    }

    public GitHubRunnerJitConfigForEnterpriseBuilder runner(final GitHubRunner runner) {
        this.runner = runner;
        return this;
    }

    public GitHubRunnerJitConfigForEnterpriseBuilder encodedJitConfig(final String encodedJitConfig) {
        this.encodedJitConfig = encodedJitConfig;
        return this;
    }

    public GitHubRunnerJitConfigForEnterprise build() {
        return new GitHubRunnerJitConfigForEnterprise(runner, encodedJitConfig);
    }
}
