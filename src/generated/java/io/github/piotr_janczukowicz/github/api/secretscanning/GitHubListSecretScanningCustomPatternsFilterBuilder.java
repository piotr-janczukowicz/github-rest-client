package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListSecretScanningCustomPatternsFilterBuilder {

    private GitHubSecretScanningCustomPatternState state;
    private GitHubSecretScanningCustomPatternPushProtection pushProtection;
    private GitHubListSecretScanningCustomPatternsDryRunStatus dryRunStatus;
    private GitHubSecretScanningCustomPatternSort sort;
    private GitHubDirection direction;

    private GitHubListSecretScanningCustomPatternsFilterBuilder() {}

    public static GitHubListSecretScanningCustomPatternsFilterBuilder builder() {
        return new GitHubListSecretScanningCustomPatternsFilterBuilder();
    }

    public static GitHubListSecretScanningCustomPatternsFilterBuilder builder(final GitHubListSecretScanningCustomPatternsFilter from) {
        return new GitHubListSecretScanningCustomPatternsFilterBuilder()
                .state(from.state())
                .pushProtection(from.pushProtection())
                .dryRunStatus(from.dryRunStatus())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListSecretScanningCustomPatternsFilterBuilder state(final GitHubSecretScanningCustomPatternState state) {
        this.state = state;
        return this;
    }

    public GitHubListSecretScanningCustomPatternsFilterBuilder pushProtection(final GitHubSecretScanningCustomPatternPushProtection pushProtection) {
        this.pushProtection = pushProtection;
        return this;
    }

    public GitHubListSecretScanningCustomPatternsFilterBuilder dryRunStatus(final GitHubListSecretScanningCustomPatternsDryRunStatus dryRunStatus) {
        this.dryRunStatus = dryRunStatus;
        return this;
    }

    public GitHubListSecretScanningCustomPatternsFilterBuilder sort(final GitHubSecretScanningCustomPatternSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListSecretScanningCustomPatternsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListSecretScanningCustomPatternsFilter build() {
        return new GitHubListSecretScanningCustomPatternsFilter(state, pushProtection, dryRunStatus, sort, direction);
    }
}
