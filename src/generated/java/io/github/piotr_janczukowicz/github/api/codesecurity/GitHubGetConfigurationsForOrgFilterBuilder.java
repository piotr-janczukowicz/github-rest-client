package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetConfigurationsForOrgFilterBuilder {

    private GitHubGetConfigurationsForOrgTargetType targetType;

    private GitHubGetConfigurationsForOrgFilterBuilder() {}

    public static GitHubGetConfigurationsForOrgFilterBuilder builder() {
        return new GitHubGetConfigurationsForOrgFilterBuilder();
    }

    public static GitHubGetConfigurationsForOrgFilterBuilder builder(final GitHubGetConfigurationsForOrgFilter from) {
        return new GitHubGetConfigurationsForOrgFilterBuilder()
                .targetType(from.targetType());
    }

    public GitHubGetConfigurationsForOrgFilterBuilder targetType(final GitHubGetConfigurationsForOrgTargetType targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitHubGetConfigurationsForOrgFilter build() {
        return new GitHubGetConfigurationsForOrgFilter(targetType);
    }
}
