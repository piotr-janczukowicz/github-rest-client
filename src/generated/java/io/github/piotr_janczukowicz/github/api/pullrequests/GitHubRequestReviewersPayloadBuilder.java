package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequestReviewersPayloadBuilder {

    private List<String> reviewers;
    private List<String> teamReviewers;

    private GitHubRequestReviewersPayloadBuilder() {}

    public static GitHubRequestReviewersPayloadBuilder builder() {
        return new GitHubRequestReviewersPayloadBuilder();
    }

    public static GitHubRequestReviewersPayloadBuilder builder(final GitHubRequestReviewersPayload from) {
        return new GitHubRequestReviewersPayloadBuilder()
                .reviewers(from.reviewers())
                .teamReviewers(from.teamReviewers());
    }

    public GitHubRequestReviewersPayloadBuilder reviewers(final List<String> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubRequestReviewersPayloadBuilder teamReviewers(final List<String> teamReviewers) {
        this.teamReviewers = teamReviewers;
        return this;
    }

    public GitHubRequestReviewersPayload build() {
        return new GitHubRequestReviewersPayload(reviewers, teamReviewers);
    }
}
