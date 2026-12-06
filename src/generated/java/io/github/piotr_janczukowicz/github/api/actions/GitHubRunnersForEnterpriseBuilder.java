package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnersForEnterpriseBuilder {

    private Integer totalCount;
    private List<GitHubRunner> runners;

    private GitHubRunnersForEnterpriseBuilder() {}

    public static GitHubRunnersForEnterpriseBuilder builder() {
        return new GitHubRunnersForEnterpriseBuilder();
    }

    public static GitHubRunnersForEnterpriseBuilder builder(final GitHubRunnersForEnterprise from) {
        return new GitHubRunnersForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubRunnersForEnterpriseBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnersForEnterpriseBuilder runners(final List<GitHubRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubRunnersForEnterprise build() {
        return new GitHubRunnersForEnterprise(totalCount, runners);
    }
}
