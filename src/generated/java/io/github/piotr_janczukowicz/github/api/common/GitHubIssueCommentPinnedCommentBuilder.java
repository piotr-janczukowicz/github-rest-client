package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueCommentPinnedCommentBuilder {

    private Instant pinnedAt;
    private GitHubSimpleUser pinnedBy;

    private GitHubIssueCommentPinnedCommentBuilder() {}

    public static GitHubIssueCommentPinnedCommentBuilder builder() {
        return new GitHubIssueCommentPinnedCommentBuilder();
    }

    public static GitHubIssueCommentPinnedCommentBuilder builder(final GitHubIssueCommentPinnedComment from) {
        return new GitHubIssueCommentPinnedCommentBuilder()
                .pinnedAt(from.pinnedAt())
                .pinnedBy(from.pinnedBy());
    }

    public GitHubIssueCommentPinnedCommentBuilder pinnedAt(final Instant pinnedAt) {
        this.pinnedAt = pinnedAt;
        return this;
    }

    public GitHubIssueCommentPinnedCommentBuilder pinnedBy(final GitHubSimpleUser pinnedBy) {
        this.pinnedBy = pinnedBy;
        return this;
    }

    public GitHubIssueCommentPinnedComment build() {
        return new GitHubIssueCommentPinnedComment(pinnedAt, pinnedBy);
    }
}
