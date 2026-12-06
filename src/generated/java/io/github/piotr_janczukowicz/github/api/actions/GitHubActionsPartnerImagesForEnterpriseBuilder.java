package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsPartnerImagesForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCuratedImage> images;

    private GitHubActionsPartnerImagesForEnterpriseBuilder() {}

    public static GitHubActionsPartnerImagesForEnterpriseBuilder builder() {
        return new GitHubActionsPartnerImagesForEnterpriseBuilder();
    }

    public static GitHubActionsPartnerImagesForEnterpriseBuilder builder(final GitHubActionsPartnerImagesForEnterprise from) {
        return new GitHubActionsPartnerImagesForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .images(from.images());
    }

    public GitHubActionsPartnerImagesForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsPartnerImagesForEnterpriseBuilder images(final List<GitHubActionsHostedRunnerCuratedImage> images) {
        this.images = images;
        return this;
    }

    public GitHubActionsPartnerImagesForEnterprise build() {
        return new GitHubActionsPartnerImagesForEnterprise(totalCount, images);
    }
}
