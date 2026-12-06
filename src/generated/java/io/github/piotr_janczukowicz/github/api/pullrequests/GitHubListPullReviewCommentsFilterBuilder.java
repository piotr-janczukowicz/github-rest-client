package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListPullReviewCommentsFilterBuilder {

    private GitHubListPullReviewCommentsSort sort;
    private GitHubListPullRequestsDirection direction;
    private Instant since;

    private GitHubListPullReviewCommentsFilterBuilder() {}

    public static GitHubListPullReviewCommentsFilterBuilder builder() {
        return new GitHubListPullReviewCommentsFilterBuilder();
    }

    public static GitHubListPullReviewCommentsFilterBuilder builder(final GitHubListPullReviewCommentsFilter from) {
        return new GitHubListPullReviewCommentsFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListPullReviewCommentsFilterBuilder sort(final GitHubListPullReviewCommentsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPullReviewCommentsFilterBuilder direction(final GitHubListPullRequestsDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPullReviewCommentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListPullReviewCommentsFilter build() {
        return new GitHubListPullReviewCommentsFilter(sort, direction, since);
    }
}
