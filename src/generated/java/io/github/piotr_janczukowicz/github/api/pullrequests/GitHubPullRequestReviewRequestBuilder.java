package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;

@Generated
public final class GitHubPullRequestReviewRequestBuilder {

    private List<GitHubSimpleUser> users;
    private List<GitHubTeam> teams;

    private GitHubPullRequestReviewRequestBuilder() {}

    public static GitHubPullRequestReviewRequestBuilder builder() {
        return new GitHubPullRequestReviewRequestBuilder();
    }

    public static GitHubPullRequestReviewRequestBuilder builder(final GitHubPullRequestReviewRequest from) {
        return new GitHubPullRequestReviewRequestBuilder()
                .users(from.users())
                .teams(from.teams());
    }

    public GitHubPullRequestReviewRequestBuilder users(final List<GitHubSimpleUser> users) {
        this.users = users;
        return this;
    }

    public GitHubPullRequestReviewRequestBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubPullRequestReviewRequest build() {
        return new GitHubPullRequestReviewRequest(users, teams);
    }
}
