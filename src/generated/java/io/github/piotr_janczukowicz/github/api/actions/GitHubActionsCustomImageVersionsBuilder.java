package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCustomImageVersionsBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCustomImageVersion> imageVersions;

    private GitHubActionsCustomImageVersionsBuilder() {}

    public static GitHubActionsCustomImageVersionsBuilder builder() {
        return new GitHubActionsCustomImageVersionsBuilder();
    }

    public static GitHubActionsCustomImageVersionsBuilder builder(final GitHubActionsCustomImageVersions from) {
        return new GitHubActionsCustomImageVersionsBuilder()
                .totalCount(from.totalCount())
                .imageVersions(from.imageVersions());
    }

    public GitHubActionsCustomImageVersionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCustomImageVersionsBuilder imageVersions(final List<GitHubActionsHostedRunnerCustomImageVersion> imageVersions) {
        this.imageVersions = imageVersions;
        return this;
    }

    public GitHubActionsCustomImageVersions build() {
        return new GitHubActionsCustomImageVersions(totalCount, imageVersions);
    }
}
