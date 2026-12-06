package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRerequestReviewersPayloadBuilder {

    private List<String> reviewers;
    private List<String> teamReviewers;

    private GitHubRerequestReviewersPayloadBuilder() {}

    public static GitHubRerequestReviewersPayloadBuilder builder() {
        return new GitHubRerequestReviewersPayloadBuilder();
    }

    public static GitHubRerequestReviewersPayloadBuilder builder(final GitHubRerequestReviewersPayload from) {
        return new GitHubRerequestReviewersPayloadBuilder()
                .reviewers(from.reviewers())
                .teamReviewers(from.teamReviewers());
    }

    public GitHubRerequestReviewersPayloadBuilder reviewers(final List<String> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubRerequestReviewersPayloadBuilder teamReviewers(final List<String> teamReviewers) {
        this.teamReviewers = teamReviewers;
        return this;
    }

    public GitHubRerequestReviewersPayload build() {
        return new GitHubRerequestReviewersPayload(reviewers, teamReviewers);
    }
}
