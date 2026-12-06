package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListDeploymentsFilterBuilder {

    private String sha;
    private String ref;
    private String task;
    private String environment;

    private GitHubListDeploymentsFilterBuilder() {}

    public static GitHubListDeploymentsFilterBuilder builder() {
        return new GitHubListDeploymentsFilterBuilder();
    }

    public static GitHubListDeploymentsFilterBuilder builder(final GitHubListDeploymentsFilter from) {
        return new GitHubListDeploymentsFilterBuilder()
                .sha(from.sha())
                .ref(from.ref())
                .task(from.task())
                .environment(from.environment());
    }

    public GitHubListDeploymentsFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubListDeploymentsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListDeploymentsFilterBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubListDeploymentsFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubListDeploymentsFilter build() {
        return new GitHubListDeploymentsFilter(sha, ref, task, environment);
    }
}
