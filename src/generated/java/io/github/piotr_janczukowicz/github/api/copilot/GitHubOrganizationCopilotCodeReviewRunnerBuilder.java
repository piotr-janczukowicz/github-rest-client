package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationCopilotCodeReviewRunnerBuilder {

    private GitHubOrganizationCopilotCodeReviewRunnerRunnerType runnerType;
    private List<String> runnerLabels;
    private String runnerGroupName;
    private boolean allowRepositoryCustomization;
    private GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy configuredBy;

    private GitHubOrganizationCopilotCodeReviewRunnerBuilder() {}

    public static GitHubOrganizationCopilotCodeReviewRunnerBuilder builder() {
        return new GitHubOrganizationCopilotCodeReviewRunnerBuilder();
    }

    public static GitHubOrganizationCopilotCodeReviewRunnerBuilder builder(final GitHubOrganizationCopilotCodeReviewRunner from) {
        return new GitHubOrganizationCopilotCodeReviewRunnerBuilder()
                .runnerType(from.runnerType())
                .runnerLabels(from.runnerLabels())
                .runnerGroupName(from.runnerGroupName())
                .allowRepositoryCustomization(from.allowRepositoryCustomization())
                .configuredBy(from.configuredBy());
    }

    public GitHubOrganizationCopilotCodeReviewRunnerBuilder runnerType(final GitHubOrganizationCopilotCodeReviewRunnerRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewRunnerBuilder runnerLabels(final List<String> runnerLabels) {
        this.runnerLabels = runnerLabels;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewRunnerBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewRunnerBuilder allowRepositoryCustomization(final boolean allowRepositoryCustomization) {
        this.allowRepositoryCustomization = allowRepositoryCustomization;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewRunnerBuilder configuredBy(final GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy configuredBy) {
        this.configuredBy = configuredBy;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewRunner build() {
        return new GitHubOrganizationCopilotCodeReviewRunner(runnerType, runnerLabels, runnerGroupName, allowRepositoryCustomization, configuredBy);
    }
}
