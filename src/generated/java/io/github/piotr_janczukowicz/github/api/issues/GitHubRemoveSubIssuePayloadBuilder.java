package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveSubIssuePayloadBuilder {

    private long subIssueId;

    private GitHubRemoveSubIssuePayloadBuilder() {}

    public static GitHubRemoveSubIssuePayloadBuilder builder() {
        return new GitHubRemoveSubIssuePayloadBuilder();
    }

    public static GitHubRemoveSubIssuePayloadBuilder builder(final GitHubRemoveSubIssuePayload from) {
        return new GitHubRemoveSubIssuePayloadBuilder()
                .subIssueId(from.subIssueId());
    }

    public GitHubRemoveSubIssuePayloadBuilder subIssueId(final long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubRemoveSubIssuePayload build() {
        return new GitHubRemoveSubIssuePayload(subIssueId);
    }
}
