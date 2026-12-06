package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPullRequestReviewBuilder {

    private long id;
    private String nodeId;
    private GitHubSimpleUser user;
    private String body;
    private GitHubPullRequestReviewState state;
    private Boolean isCopilotCodeReview;
    private String copilotCodeReviewEffort;
    private String htmlUrl;
    private String pullRequestUrl;
    private GitHubPullRequestReviewLinks links;
    private Instant submittedAt;
    private String commitId;
    private String bodyHtml;
    private String bodyText;
    private GitHubAuthorAssociation authorAssociation;

    private GitHubPullRequestReviewBuilder() {}

    public static GitHubPullRequestReviewBuilder builder() {
        return new GitHubPullRequestReviewBuilder();
    }

    public static GitHubPullRequestReviewBuilder builder(final GitHubPullRequestReview from) {
        return new GitHubPullRequestReviewBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .user(from.user())
                .body(from.body())
                .state(from.state())
                .isCopilotCodeReview(from.isCopilotCodeReview())
                .copilotCodeReviewEffort(from.copilotCodeReviewEffort())
                .htmlUrl(from.htmlUrl())
                .pullRequestUrl(from.pullRequestUrl())
                .links(from.links())
                .submittedAt(from.submittedAt())
                .commitId(from.commitId())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText())
                .authorAssociation(from.authorAssociation());
    }

    public GitHubPullRequestReviewBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestReviewBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestReviewBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestReviewBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestReviewBuilder state(final GitHubPullRequestReviewState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestReviewBuilder isCopilotCodeReview(final Boolean isCopilotCodeReview) {
        this.isCopilotCodeReview = isCopilotCodeReview;
        return this;
    }

    public GitHubPullRequestReviewBuilder copilotCodeReviewEffort(final String copilotCodeReviewEffort) {
        this.copilotCodeReviewEffort = copilotCodeReviewEffort;
        return this;
    }

    public GitHubPullRequestReviewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestReviewBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubPullRequestReviewBuilder links(final GitHubPullRequestReviewLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestReviewBuilder submittedAt(final Instant submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    public GitHubPullRequestReviewBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubPullRequestReviewBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubPullRequestReviewBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubPullRequestReviewBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestReview build() {
        return new GitHubPullRequestReview(id, nodeId, user, body, state, isCopilotCodeReview, copilotCodeReviewEffort, htmlUrl, pullRequestUrl, links, submittedAt, commitId, bodyHtml, bodyText, authorAssociation);
    }
}
