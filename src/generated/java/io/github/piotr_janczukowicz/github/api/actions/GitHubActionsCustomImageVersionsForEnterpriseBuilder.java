package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubActionsCustomImageVersionsForEnterpriseBuilder {

    private int totalCount;
    private List<GitHubActionsHostedRunnerCustomImageVersion> imageVersions;

    private GitHubActionsCustomImageVersionsForEnterpriseBuilder() {}

    public static GitHubActionsCustomImageVersionsForEnterpriseBuilder builder() {
        return new GitHubActionsCustomImageVersionsForEnterpriseBuilder();
    }

    public static GitHubActionsCustomImageVersionsForEnterpriseBuilder builder(final GitHubActionsCustomImageVersionsForEnterprise from) {
        return new GitHubActionsCustomImageVersionsForEnterpriseBuilder()
                .totalCount(from.totalCount())
                .imageVersions(from.imageVersions());
    }

    public GitHubActionsCustomImageVersionsForEnterpriseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubActionsCustomImageVersionsForEnterpriseBuilder imageVersions(final List<GitHubActionsHostedRunnerCustomImageVersion> imageVersions) {
        this.imageVersions = imageVersions;
        return this;
    }

    public GitHubActionsCustomImageVersionsForEnterprise build() {
        return new GitHubActionsCustomImageVersionsForEnterprise(totalCount, imageVersions);
    }
}
