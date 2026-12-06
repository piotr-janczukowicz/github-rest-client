package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerPlatformsBuilder {

    private int totalCount;
    private List<String> platforms;

    private GitHubActionsHostedRunnerPlatformsBuilder() {}

    public static GitHubActionsHostedRunnerPlatformsBuilder builder() {
        return new GitHubActionsHostedRunnerPlatformsBuilder();
    }

    public static GitHubActionsHostedRunnerPlatformsBuilder builder(final GitHubActionsHostedRunnerPlatforms from) {
        return new GitHubActionsHostedRunnerPlatformsBuilder()
                .totalCount(from.totalCount())
                .platforms(from.platforms());
    }

    public GitHubActionsHostedRunnerPlatformsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnerPlatformsBuilder platforms(final List<String> platforms) {
        this.platforms = platforms;
        return this;
    }

    public GitHubActionsHostedRunnerPlatforms build() {
        return new GitHubActionsHostedRunnerPlatforms(totalCount, platforms);
    }
}
