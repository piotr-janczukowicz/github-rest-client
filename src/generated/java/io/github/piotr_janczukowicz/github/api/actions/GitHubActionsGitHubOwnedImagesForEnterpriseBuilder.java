package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsGitHubOwnedImagesForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCuratedImage> images;

    private GitHubActionsGitHubOwnedImagesForEnterpriseBuilder() {}

    public static GitHubActionsGitHubOwnedImagesForEnterpriseBuilder builder() {
        return new GitHubActionsGitHubOwnedImagesForEnterpriseBuilder();
    }

    public static GitHubActionsGitHubOwnedImagesForEnterpriseBuilder builder(final GitHubActionsGitHubOwnedImagesForEnterprise from) {
        return new GitHubActionsGitHubOwnedImagesForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .images(from.images());
    }

    public GitHubActionsGitHubOwnedImagesForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsGitHubOwnedImagesForEnterpriseBuilder images(final List<GitHubActionsHostedRunnerCuratedImage> images) {
        this.images = images;
        return this;
    }

    public GitHubActionsGitHubOwnedImagesForEnterprise build() {
        return new GitHubActionsGitHubOwnedImagesForEnterprise(totalCount, images);
    }
}
