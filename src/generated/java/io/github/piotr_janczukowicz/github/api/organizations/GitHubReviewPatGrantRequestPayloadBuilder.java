package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubReviewPatGrantRequestPayloadBuilder {

    private GitHubOrganizationPatGrantReviewAction action;
    private OptionalNull<String> reason;

    private GitHubReviewPatGrantRequestPayloadBuilder() {}

    public static GitHubReviewPatGrantRequestPayloadBuilder builder() {
        return new GitHubReviewPatGrantRequestPayloadBuilder();
    }

    public static GitHubReviewPatGrantRequestPayloadBuilder builder(final GitHubReviewPatGrantRequestPayload from) {
        return new GitHubReviewPatGrantRequestPayloadBuilder()
                .action(from.action())
                .reason(from.reason());
    }

    public GitHubReviewPatGrantRequestPayloadBuilder action(final GitHubOrganizationPatGrantReviewAction action) {
        this.action = action;
        return this;
    }

    public GitHubReviewPatGrantRequestPayloadBuilder reason(final OptionalNull<String> reason) {
        this.reason = reason;
        return this;
    }

    public GitHubReviewPatGrantRequestPayload build() {
        return new GitHubReviewPatGrantRequestPayload(action, reason);
    }
}
