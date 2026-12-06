package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListRepoReviewCommentsFilterBuilder {

    private GitHubListRepoReviewCommentsSort sort;
    private GitHubListPullRequestsDirection direction;
    private Instant since;

    private GitHubListRepoReviewCommentsFilterBuilder() {}

    public static GitHubListRepoReviewCommentsFilterBuilder builder() {
        return new GitHubListRepoReviewCommentsFilterBuilder();
    }

    public static GitHubListRepoReviewCommentsFilterBuilder builder(final GitHubListRepoReviewCommentsFilter from) {
        return new GitHubListRepoReviewCommentsFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListRepoReviewCommentsFilterBuilder sort(final GitHubListRepoReviewCommentsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepoReviewCommentsFilterBuilder direction(final GitHubListPullRequestsDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepoReviewCommentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListRepoReviewCommentsFilter build() {
        return new GitHubListRepoReviewCommentsFilter(sort, direction, since);
    }
}
