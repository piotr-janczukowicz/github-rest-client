package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReprioritizeSubIssuePayloadBuilder {

    private long subIssueId;
    private Long afterId;
    private Long beforeId;

    private GitHubReprioritizeSubIssuePayloadBuilder() {}

    public static GitHubReprioritizeSubIssuePayloadBuilder builder() {
        return new GitHubReprioritizeSubIssuePayloadBuilder();
    }

    public static GitHubReprioritizeSubIssuePayloadBuilder builder(final GitHubReprioritizeSubIssuePayload from) {
        return new GitHubReprioritizeSubIssuePayloadBuilder()
                .subIssueId(from.subIssueId())
                .afterId(from.afterId())
                .beforeId(from.beforeId());
    }

    public GitHubReprioritizeSubIssuePayloadBuilder subIssueId(final long subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubReprioritizeSubIssuePayloadBuilder afterId(final Long afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubReprioritizeSubIssuePayloadBuilder beforeId(final Long beforeId) {
        this.beforeId = beforeId;
        return this;
    }

    public GitHubReprioritizeSubIssuePayload build() {
        return new GitHubReprioritizeSubIssuePayload(subIssueId, afterId, beforeId);
    }
}
