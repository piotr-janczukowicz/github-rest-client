package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddSubIssuePayloadBuilder {

    private long subIssueId;
    private Boolean replaceParent;

    private GitHubAddSubIssuePayloadBuilder() {}

    public static GitHubAddSubIssuePayloadBuilder builder() {
        return new GitHubAddSubIssuePayloadBuilder();
    }

    public static GitHubAddSubIssuePayloadBuilder builder(final GitHubAddSubIssuePayload from) {
        return new GitHubAddSubIssuePayloadBuilder()
                .subIssueId(from.subIssueId())
                .replaceParent(from.replaceParent());
    }

    public GitHubAddSubIssuePayloadBuilder subIssueId(final long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubAddSubIssuePayloadBuilder replaceParent(final Boolean replaceParent) {
        this.replaceParent = replaceParent;
        return this;
    }

    public GitHubAddSubIssuePayload build() {
        return new GitHubAddSubIssuePayload(subIssueId, replaceParent);
    }
}
