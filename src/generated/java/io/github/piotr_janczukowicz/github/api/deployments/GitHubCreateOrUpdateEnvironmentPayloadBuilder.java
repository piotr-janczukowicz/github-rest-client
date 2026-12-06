package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateEnvironmentPayloadBuilder {

    private Integer waitTimer;
    private Boolean preventSelfReview;
    private OptionalNull<List<GitHubCreateOrUpdateEnvironmentReviewerPayload>> reviewers;
    private OptionalNull<GitHubDeploymentBranchPolicySettings> deploymentBranchPolicy;

    private GitHubCreateOrUpdateEnvironmentPayloadBuilder() {}

    public static GitHubCreateOrUpdateEnvironmentPayloadBuilder builder() {
        return new GitHubCreateOrUpdateEnvironmentPayloadBuilder();
    }

    public static GitHubCreateOrUpdateEnvironmentPayloadBuilder builder(final GitHubCreateOrUpdateEnvironmentPayload from) {
        return new GitHubCreateOrUpdateEnvironmentPayloadBuilder()
                .waitTimer(from.waitTimer())
                .preventSelfReview(from.preventSelfReview())
                .reviewers(from.reviewers())
                .deploymentBranchPolicy(from.deploymentBranchPolicy());
    }

    public GitHubCreateOrUpdateEnvironmentPayloadBuilder waitTimer(final Integer waitTimer) {
        this.waitTimer = waitTimer;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentPayloadBuilder preventSelfReview(final Boolean preventSelfReview) {
        this.preventSelfReview = preventSelfReview;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentPayloadBuilder reviewers(final OptionalNull<List<GitHubCreateOrUpdateEnvironmentReviewerPayload>> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentPayloadBuilder deploymentBranchPolicy(final OptionalNull<GitHubDeploymentBranchPolicySettings> deploymentBranchPolicy) {
        this.deploymentBranchPolicy = deploymentBranchPolicy;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentPayload build() {
        return new GitHubCreateOrUpdateEnvironmentPayload(waitTimer, preventSelfReview, reviewers, deploymentBranchPolicy);
    }
}
