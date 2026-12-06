package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepositoryAdvisoryCommentPayloadBuilder {

    private String body;

    private GitHubCreateRepositoryAdvisoryCommentPayloadBuilder() {}

    public static GitHubCreateRepositoryAdvisoryCommentPayloadBuilder builder() {
        return new GitHubCreateRepositoryAdvisoryCommentPayloadBuilder();
    }

    public static GitHubCreateRepositoryAdvisoryCommentPayloadBuilder builder(final GitHubCreateRepositoryAdvisoryCommentPayload from) {
        return new GitHubCreateRepositoryAdvisoryCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubCreateRepositoryAdvisoryCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryCommentPayload build() {
        return new GitHubCreateRepositoryAdvisoryCommentPayload(body);
    }
}
