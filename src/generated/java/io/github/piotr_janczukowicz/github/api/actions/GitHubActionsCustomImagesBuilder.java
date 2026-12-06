package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCustomImagesBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCustomImage> images;

    private GitHubActionsCustomImagesBuilder() {}

    public static GitHubActionsCustomImagesBuilder builder() {
        return new GitHubActionsCustomImagesBuilder();
    }

    public static GitHubActionsCustomImagesBuilder builder(final GitHubActionsCustomImages from) {
        return new GitHubActionsCustomImagesBuilder()
                .totalCount(from.totalCount())
                .images(from.images());
    }

    public GitHubActionsCustomImagesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCustomImagesBuilder images(final List<GitHubActionsHostedRunnerCustomImage> images) {
        this.images = images;
        return this;
    }

    public GitHubActionsCustomImages build() {
        return new GitHubActionsCustomImages(totalCount, images);
    }
}
