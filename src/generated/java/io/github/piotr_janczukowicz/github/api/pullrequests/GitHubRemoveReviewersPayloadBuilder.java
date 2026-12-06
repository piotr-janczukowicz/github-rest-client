package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveReviewersPayloadBuilder {

    private List<String> reviewers;
    private List<String> teamReviewers;

    private GitHubRemoveReviewersPayloadBuilder() {}

    public static GitHubRemoveReviewersPayloadBuilder builder() {
        return new GitHubRemoveReviewersPayloadBuilder();
    }

    public static GitHubRemoveReviewersPayloadBuilder builder(final GitHubRemoveReviewersPayload from) {
        return new GitHubRemoveReviewersPayloadBuilder()
                .reviewers(from.reviewers())
                .teamReviewers(from.teamReviewers());
    }

    public GitHubRemoveReviewersPayloadBuilder reviewers(final List<String> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubRemoveReviewersPayloadBuilder teamReviewers(final List<String> teamReviewers) {
        this.teamReviewers = teamReviewers;
        return this;
    }

    public GitHubRemoveReviewersPayload build() {
        return new GitHubRemoveReviewersPayload(reviewers, teamReviewers);
    }
}
