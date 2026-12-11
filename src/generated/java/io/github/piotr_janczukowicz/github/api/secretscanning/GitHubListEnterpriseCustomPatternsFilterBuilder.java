package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListEnterpriseCustomPatternsFilterBuilder {

    private GitHubSecretScanningCustomPatternState state;
    private GitHubSecretScanningCustomPatternPushProtection pushProtection;
    private GitHubListEnterpriseCustomPatternsDryRunStatus dryRunStatus;
    private GitHubSecretScanningCustomPatternSort sort;
    private GitHubDirection direction;

    private GitHubListEnterpriseCustomPatternsFilterBuilder() {}

    public static GitHubListEnterpriseCustomPatternsFilterBuilder builder() {
        return new GitHubListEnterpriseCustomPatternsFilterBuilder();
    }

    public static GitHubListEnterpriseCustomPatternsFilterBuilder builder(final GitHubListEnterpriseCustomPatternsFilter from) {
        return new GitHubListEnterpriseCustomPatternsFilterBuilder()
                .state(from.state())
                .pushProtection(from.pushProtection())
                .dryRunStatus(from.dryRunStatus())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListEnterpriseCustomPatternsFilterBuilder state(final GitHubSecretScanningCustomPatternState state) {
        this.state = state;
        return this;
    }

    public GitHubListEnterpriseCustomPatternsFilterBuilder pushProtection(final GitHubSecretScanningCustomPatternPushProtection pushProtection) {
        this.pushProtection = pushProtection;
        return this;
    }

    public GitHubListEnterpriseCustomPatternsFilterBuilder dryRunStatus(final GitHubListEnterpriseCustomPatternsDryRunStatus dryRunStatus) {
        this.dryRunStatus = dryRunStatus;
        return this;
    }

    public GitHubListEnterpriseCustomPatternsFilterBuilder sort(final GitHubSecretScanningCustomPatternSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListEnterpriseCustomPatternsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListEnterpriseCustomPatternsFilter build() {
        return new GitHubListEnterpriseCustomPatternsFilter(state, pushProtection, dryRunStatus, sort, direction);
    }
}
