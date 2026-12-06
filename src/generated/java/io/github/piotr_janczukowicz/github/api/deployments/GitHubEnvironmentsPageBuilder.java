package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnvironmentsPageBuilder {

    private Integer totalCount;
    private List<GitHubEnvironment> environments;

    private GitHubEnvironmentsPageBuilder() {}

    public static GitHubEnvironmentsPageBuilder builder() {
        return new GitHubEnvironmentsPageBuilder();
    }

    public static GitHubEnvironmentsPageBuilder builder(final GitHubEnvironmentsPage from) {
        return new GitHubEnvironmentsPageBuilder()
                .totalCount(from.totalCount())
                .environments(from.environments());
    }

    public GitHubEnvironmentsPageBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubEnvironmentsPageBuilder environments(final List<GitHubEnvironment> environments) {
        this.environments = environments;
        return this;
    }

    public GitHubEnvironmentsPage build() {
        return new GitHubEnvironmentsPage(totalCount, environments);
    }
}
