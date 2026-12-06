package io.github.piotr_janczukowicz.github.api.ratelimit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRateLimitResourcesBuilder {

    private GitHubRateLimit core;
    private GitHubRateLimit graphql;
    private GitHubRateLimit search;
    private GitHubRateLimit codeSearch;
    private GitHubRateLimit sourceImport;
    private GitHubRateLimit integrationManifest;
    private GitHubRateLimit actionsRunnerRegistration;
    private GitHubRateLimit scim;
    private GitHubRateLimit dependencySnapshots;
    private GitHubRateLimit dependencySbom;
    private GitHubRateLimit codeScanningAutofix;
    private GitHubRateLimit copilotUsageRecords;

    private GitHubRateLimitResourcesBuilder() {}

    public static GitHubRateLimitResourcesBuilder builder() {
        return new GitHubRateLimitResourcesBuilder();
    }

    public static GitHubRateLimitResourcesBuilder builder(final GitHubRateLimitResources from) {
        return new GitHubRateLimitResourcesBuilder()
                .core(from.core())
                .graphql(from.graphql())
                .search(from.search())
                .codeSearch(from.codeSearch())
                .sourceImport(from.sourceImport())
                .integrationManifest(from.integrationManifest())
                .actionsRunnerRegistration(from.actionsRunnerRegistration())
                .scim(from.scim())
                .dependencySnapshots(from.dependencySnapshots())
                .dependencySbom(from.dependencySbom())
                .codeScanningAutofix(from.codeScanningAutofix())
                .copilotUsageRecords(from.copilotUsageRecords());
    }

    public GitHubRateLimitResourcesBuilder core(final GitHubRateLimit core) {
        this.core = core;
        return this;
    }

    public GitHubRateLimitResourcesBuilder graphql(final GitHubRateLimit graphql) {
        this.graphql = graphql;
        return this;
    }

    public GitHubRateLimitResourcesBuilder search(final GitHubRateLimit search) {
        this.search = search;
        return this;
    }

    public GitHubRateLimitResourcesBuilder codeSearch(final GitHubRateLimit codeSearch) {
        this.codeSearch = codeSearch;
        return this;
    }

    public GitHubRateLimitResourcesBuilder sourceImport(final GitHubRateLimit sourceImport) {
        this.sourceImport = sourceImport;
        return this;
    }

    public GitHubRateLimitResourcesBuilder integrationManifest(final GitHubRateLimit integrationManifest) {
        this.integrationManifest = integrationManifest;
        return this;
    }

    public GitHubRateLimitResourcesBuilder actionsRunnerRegistration(final GitHubRateLimit actionsRunnerRegistration) {
        this.actionsRunnerRegistration = actionsRunnerRegistration;
        return this;
    }

    public GitHubRateLimitResourcesBuilder scim(final GitHubRateLimit scim) {
        this.scim = scim;
        return this;
    }

    public GitHubRateLimitResourcesBuilder dependencySnapshots(final GitHubRateLimit dependencySnapshots) {
        this.dependencySnapshots = dependencySnapshots;
        return this;
    }

    public GitHubRateLimitResourcesBuilder dependencySbom(final GitHubRateLimit dependencySbom) {
        this.dependencySbom = dependencySbom;
        return this;
    }

    public GitHubRateLimitResourcesBuilder codeScanningAutofix(final GitHubRateLimit codeScanningAutofix) {
        this.codeScanningAutofix = codeScanningAutofix;
        return this;
    }

    public GitHubRateLimitResourcesBuilder copilotUsageRecords(final GitHubRateLimit copilotUsageRecords) {
        this.copilotUsageRecords = copilotUsageRecords;
        return this;
    }

    public GitHubRateLimitResources build() {
        return new GitHubRateLimitResources(core, graphql, search, codeSearch, sourceImport, integrationManifest, actionsRunnerRegistration, scim, dependencySnapshots, dependencySbom, codeScanningAutofix, copilotUsageRecords);
    }
}
