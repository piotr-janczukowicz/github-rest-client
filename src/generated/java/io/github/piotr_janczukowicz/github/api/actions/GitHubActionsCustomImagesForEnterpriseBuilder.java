package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCustomImagesForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCustomImage> images;

    private GitHubActionsCustomImagesForEnterpriseBuilder() {}

    public static GitHubActionsCustomImagesForEnterpriseBuilder builder() {
        return new GitHubActionsCustomImagesForEnterpriseBuilder();
    }

    public static GitHubActionsCustomImagesForEnterpriseBuilder builder(final GitHubActionsCustomImagesForEnterprise from) {
        return new GitHubActionsCustomImagesForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .images(from.images());
    }

    public GitHubActionsCustomImagesForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCustomImagesForEnterpriseBuilder images(final List<GitHubActionsHostedRunnerCustomImage> images) {
        this.images = images;
        return this;
    }

    public GitHubActionsCustomImagesForEnterprise build() {
        return new GitHubActionsCustomImagesForEnterprise(totalCount, images);
    }
}
