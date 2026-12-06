package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestSimpleBuilder {

    private String url;
    private long id;
    private String nodeId;
    private String htmlUrl;
    private String diffUrl;
    private String patchUrl;
    private String issueUrl;
    private String commitsUrl;
    private String reviewCommentsUrl;
    private String reviewCommentUrl;
    private String commentsUrl;
    private String statusesUrl;
    private int number;
    private String state;
    private boolean locked;
    private String title;
    private GitHubSimpleUser user;
    private String body;
    private List<GitHubPullRequestLabel> labels;
    private GitHubMilestone milestone;
    private String activeLockReason;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant mergedAt;
    private List<GitHubSimpleUser> assignees;
    private List<GitHubSimpleUser> requestedReviewers;
    private List<GitHubTeam> requestedTeams;
    private GitHubPullRequestBranchRef head;
    private GitHubPullRequestBranchRef base;
    private GitHubPullRequestSimpleLinks links;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubAutoMerge autoMerge;
    private GitHubPullRequestStack stack;
    private Boolean draft;

    private GitHubPullRequestSimpleBuilder() {}

    public static GitHubPullRequestSimpleBuilder builder() {
        return new GitHubPullRequestSimpleBuilder();
    }

    public static GitHubPullRequestSimpleBuilder builder(final GitHubPullRequestSimple from) {
        return new GitHubPullRequestSimpleBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .htmlUrl(from.htmlUrl())
                .diffUrl(from.diffUrl())
                .patchUrl(from.patchUrl())
                .issueUrl(from.issueUrl())
                .commitsUrl(from.commitsUrl())
                .reviewCommentsUrl(from.reviewCommentsUrl())
                .reviewCommentUrl(from.reviewCommentUrl())
                .commentsUrl(from.commentsUrl())
                .statusesUrl(from.statusesUrl())
                .number(from.number())
                .state(from.state())
                .locked(from.locked())
                .title(from.title())
                .user(from.user())
                .body(from.body())
                .labels(from.labels())
                .milestone(from.milestone())
                .activeLockReason(from.activeLockReason())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .mergedAt(from.mergedAt())
                .assignees(from.assignees())
                .requestedReviewers(from.requestedReviewers())
                .requestedTeams(from.requestedTeams())
                .head(from.head())
                .base(from.base())
                .links(from.links())
                .authorAssociation(from.authorAssociation())
                .autoMerge(from.autoMerge())
                .stack(from.stack())
                .draft(from.draft());
    }

    public GitHubPullRequestSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubPullRequestSimpleBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestSimpleBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestSimpleBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubPullRequestSimpleBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPullRequestSimpleBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestSimpleBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestSimpleBuilder labels(final List<GitHubPullRequestLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubPullRequestSimpleBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubPullRequestSimpleBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubPullRequestSimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestSimpleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestSimpleBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubPullRequestSimpleBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestSimpleBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubPullRequestSimpleBuilder requestedReviewers(final List<GitHubSimpleUser> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubPullRequestSimpleBuilder requestedTeams(final List<GitHubTeam> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubPullRequestSimpleBuilder head(final GitHubPullRequestBranchRef head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestSimpleBuilder base(final GitHubPullRequestBranchRef base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestSimpleBuilder links(final GitHubPullRequestSimpleLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestSimpleBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestSimpleBuilder autoMerge(final GitHubAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubPullRequestSimpleBuilder stack(final GitHubPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubPullRequestSimpleBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestSimple build() {
        return new GitHubPullRequestSimple(url, id, nodeId, htmlUrl, diffUrl, patchUrl, issueUrl, commitsUrl, reviewCommentsUrl, reviewCommentUrl, commentsUrl, statusesUrl, number, state, locked, title, user, body, labels, milestone, activeLockReason, createdAt, updatedAt, closedAt, mergedAt, assignees, requestedReviewers, requestedTeams, head, base, links, authorAssociation, autoMerge, stack, draft);
    }
}
