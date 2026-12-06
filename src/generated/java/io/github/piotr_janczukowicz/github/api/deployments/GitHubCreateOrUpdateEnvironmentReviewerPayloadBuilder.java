package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;

@Generated
public final class GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder {

    private GitHubDeploymentReviewerType type;
    private Long id;

    private GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder() {}

    public static GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder builder() {
        return new GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder();
    }

    public static GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder builder(final GitHubCreateOrUpdateEnvironmentReviewerPayload from) {
        return new GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder()
                .type(from.type())
                .id(from.id());
    }

    public GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder type(final GitHubDeploymentReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentReviewerPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateOrUpdateEnvironmentReviewerPayload build() {
        return new GitHubCreateOrUpdateEnvironmentReviewerPayload(type, id);
    }
}
