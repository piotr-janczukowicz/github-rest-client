package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddRelatesToPayloadBuilder {

    private long issueId;

    private GitHubAddRelatesToPayloadBuilder() {}

    public static GitHubAddRelatesToPayloadBuilder builder() {
        return new GitHubAddRelatesToPayloadBuilder();
    }

    public static GitHubAddRelatesToPayloadBuilder builder(final GitHubAddRelatesToPayload from) {
        return new GitHubAddRelatesToPayloadBuilder()
                .issueId(from.issueId());
    }

    public GitHubAddRelatesToPayloadBuilder issueId(final long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddRelatesToPayload build() {
        return new GitHubAddRelatesToPayload(issueId);
    }
}
