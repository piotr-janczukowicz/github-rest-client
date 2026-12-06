package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPullRequestReviewEventReviewBuilder {

    private Long id;
    private String nodeId;
    private GitHubSimpleUser user;
    private String body;
    private String commitId;
    private Instant submittedAt;
    private String state;
    private String htmlUrl;
    private String pullRequestUrl;
    private GitHubPullRequestReviewEventReviewLinks links;
    private Instant updatedAt;
    private GitHubAuthorAssociation authorAssociation;

    private GitHubPullRequestReviewEventReviewBuilder() {}

    public static GitHubPullRequestReviewEventReviewBuilder builder() {
        return new GitHubPullRequestReviewEventReviewBuilder();
    }

    public static GitHubPullRequestReviewEventReviewBuilder builder(final GitHubPullRequestReviewEventReview from) {
        return new GitHubPullRequestReviewEventReviewBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .user(from.user())
                .body(from.body())
                .commitId(from.commitId())
                .submittedAt(from.submittedAt())
                .state(from.state())
                .htmlUrl(from.htmlUrl())
                .pullRequestUrl(from.pullRequestUrl())
                .links(from.links())
                .updatedAt(from.updatedAt())
                .authorAssociation(from.authorAssociation());
    }

    public GitHubPullRequestReviewEventReviewBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder submittedAt(final Instant submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder links(final GitHubPullRequestReviewEventReviewLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestReviewEventReviewBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestReviewEventReview build() {
        return new GitHubPullRequestReviewEventReview(id, nodeId, user, body, commitId, submittedAt, state, htmlUrl, pullRequestUrl, links, updatedAt, authorAssociation);
    }
}
