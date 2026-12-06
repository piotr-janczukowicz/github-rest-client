package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder {

    private String body;

    private GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder() {}

    public static GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder builder() {
        return new GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder();
    }

    public static GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder builder(final GitHubUpdateRepositoryAdvisoryCommentPayload from) {
        return new GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubUpdateRepositoryAdvisoryCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryCommentPayload build() {
        return new GitHubUpdateRepositoryAdvisoryCommentPayload(body);
    }
}
