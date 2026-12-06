package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCodeScanningBuilder {

    private GitHubRepositoryRuleCodeScanningType type;
    private GitHubRepositoryRuleCodeScanningParameters parameters;

    private GitHubRepositoryRuleCodeScanningBuilder() {}

    public static GitHubRepositoryRuleCodeScanningBuilder builder() {
        return new GitHubRepositoryRuleCodeScanningBuilder();
    }

    public static GitHubRepositoryRuleCodeScanningBuilder builder(final GitHubRepositoryRuleCodeScanning from) {
        return new GitHubRepositoryRuleCodeScanningBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCodeScanningBuilder type(final GitHubRepositoryRuleCodeScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningBuilder parameters(final GitHubRepositoryRuleCodeScanningParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeScanning build() {
        return new GitHubRepositoryRuleCodeScanning(type, parameters);
    }
}
