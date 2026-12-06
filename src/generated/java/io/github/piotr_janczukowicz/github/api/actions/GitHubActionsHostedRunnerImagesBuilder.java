package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerImagesBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCuratedImage> images;

    private GitHubActionsHostedRunnerImagesBuilder() {}

    public static GitHubActionsHostedRunnerImagesBuilder builder() {
        return new GitHubActionsHostedRunnerImagesBuilder();
    }

    public static GitHubActionsHostedRunnerImagesBuilder builder(final GitHubActionsHostedRunnerImages from) {
        return new GitHubActionsHostedRunnerImagesBuilder()
                .totalCount(from.totalCount())
                .images(from.images());
    }

    public GitHubActionsHostedRunnerImagesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsHostedRunnerImagesBuilder images(final List<GitHubActionsHostedRunnerCuratedImage> images) {
        this.images = images;
        return this;
    }

    public GitHubActionsHostedRunnerImages build() {
        return new GitHubActionsHostedRunnerImages(totalCount, images);
    }
}
