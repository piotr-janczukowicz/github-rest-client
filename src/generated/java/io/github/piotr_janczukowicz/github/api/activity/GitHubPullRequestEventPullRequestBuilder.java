package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAutoMerge;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimpleLinks;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestStack;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestEventPullRequestBuilder {

    private long id;
    private int number;
    private String url;
    private GitHubPullRequestEventPullRequestRef head;
    private GitHubPullRequestEventPullRequestRef base;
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
    private GitHubPullRequestUpdateState state;
    private Boolean locked;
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
    private List<GitHubTeamSimple> requestedTeams;
    private GitHubPullRequestSimpleLinks links;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubAutoMerge autoMerge;
    private GitHubPullRequestStack stack;
    private Boolean draft;
    private Boolean merged;
    private Boolean mergeable;
    private Boolean rebaseable;
    private String mergeableState;
    private GitHubSimpleUser mergedBy;
    private Integer comments;
    private Integer reviewComments;
    private Boolean maintainerCanModify;
    private Integer commits;
    private Integer additions;
    private Integer deletions;
    private Integer changedFiles;

    private GitHubPullRequestEventPullRequestBuilder() {}

    public static GitHubPullRequestEventPullRequestBuilder builder() {
        return new GitHubPullRequestEventPullRequestBuilder();
    }

    public static GitHubPullRequestEventPullRequestBuilder builder(final GitHubPullRequestEventPullRequest from) {
        return new GitHubPullRequestEventPullRequestBuilder()
                .id(from.id())
                .number(from.number())
                .url(from.url())
                .head(from.head())
                .base(from.base())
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
                .links(from.links())
                .authorAssociation(from.authorAssociation())
                .autoMerge(from.autoMerge())
                .stack(from.stack())
                .draft(from.draft())
                .merged(from.merged())
                .mergeable(from.mergeable())
                .rebaseable(from.rebaseable())
                .mergeableState(from.mergeableState())
                .mergedBy(from.mergedBy())
                .comments(from.comments())
                .reviewComments(from.reviewComments())
                .maintainerCanModify(from.maintainerCanModify())
                .commits(from.commits())
                .additions(from.additions())
                .deletions(from.deletions())
                .changedFiles(from.changedFiles());
    }

    public GitHubPullRequestEventPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder head(final GitHubPullRequestEventPullRequestRef head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder base(final GitHubPullRequestEventPullRequestRef base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder state(final GitHubPullRequestUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder labels(final List<GitHubPullRequestLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder requestedReviewers(final List<GitHubSimpleUser> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder requestedTeams(final List<GitHubTeamSimple> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder links(final GitHubPullRequestSimpleLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder autoMerge(final GitHubAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder stack(final GitHubPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder mergedBy(final GitHubSimpleUser mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder reviewComments(final Integer reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubPullRequestEventPullRequestBuilder changedFiles(final Integer changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubPullRequestEventPullRequest build() {
        return new GitHubPullRequestEventPullRequest(id, number, url, head, base, nodeId, htmlUrl, diffUrl, patchUrl, issueUrl, commitsUrl, reviewCommentsUrl, reviewCommentUrl, commentsUrl, statusesUrl, state, locked, title, user, body, labels, milestone, activeLockReason, createdAt, updatedAt, closedAt, mergedAt, assignees, requestedReviewers, requestedTeams, links, authorAssociation, autoMerge, stack, draft, merged, mergeable, rebaseable, mergeableState, mergedBy, comments, reviewComments, maintainerCanModify, commits, additions, deletions, changedFiles);
    }
}
