package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubSetOrganizationCodeReviewRunnerPayloadBuilder {

    private GitHubSetOrganizationCodeReviewRunnerRunnerType runnerType;
    private OptionalNull<List<String>> runnerLabels;
    private OptionalNull<String> runnerGroupName;
    private Boolean allowRepositoryCustomization;

    private GitHubSetOrganizationCodeReviewRunnerPayloadBuilder() {}

    public static GitHubSetOrganizationCodeReviewRunnerPayloadBuilder builder() {
        return new GitHubSetOrganizationCodeReviewRunnerPayloadBuilder();
    }

    public static GitHubSetOrganizationCodeReviewRunnerPayloadBuilder builder(final GitHubSetOrganizationCodeReviewRunnerPayload from) {
        return new GitHubSetOrganizationCodeReviewRunnerPayloadBuilder()
                .runnerType(from.runnerType())
                .runnerLabels(from.runnerLabels())
                .runnerGroupName(from.runnerGroupName())
                .allowRepositoryCustomization(from.allowRepositoryCustomization());
    }

    public GitHubSetOrganizationCodeReviewRunnerPayloadBuilder runnerType(final GitHubSetOrganizationCodeReviewRunnerRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitHubSetOrganizationCodeReviewRunnerPayloadBuilder runnerLabels(final OptionalNull<List<String>> runnerLabels) {
        this.runnerLabels = runnerLabels;
        return this;
    }

    public GitHubSetOrganizationCodeReviewRunnerPayloadBuilder runnerGroupName(final OptionalNull<String> runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubSetOrganizationCodeReviewRunnerPayloadBuilder allowRepositoryCustomization(final Boolean allowRepositoryCustomization) {
        this.allowRepositoryCustomization = allowRepositoryCustomization;
        return this;
    }

    public GitHubSetOrganizationCodeReviewRunnerPayload build() {
        return new GitHubSetOrganizationCodeReviewRunnerPayload(runnerType, runnerLabels, runnerGroupName, allowRepositoryCustomization);
    }
}
