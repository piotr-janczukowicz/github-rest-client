package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAutoMerge;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestBranchRef;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimpleLinks;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestStack;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestBuilder {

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
    private GitHubPullRequestUpdateState state;
    private boolean locked;
    private String title;
    private GitHubSimpleUser user;
    private String body;
    private List<GitHubPullRequestLabelItem> labels;
    private GitHubMilestone milestone;
    private String activeLockReason;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant mergedAt;
    private List<GitHubSimpleUser> assignees;
    private List<GitHubSimpleUser> requestedReviewers;
    private List<GitHubTeamSimple> requestedTeams;
    private GitHubPullRequestBranchRef head;
    private GitHubPullRequestBranchRef base;
    private GitHubPullRequestSimpleLinks links;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubAutoMerge autoMerge;
    private GitHubPullRequestStack stack;
    private Boolean draft;
    private boolean merged;
    private Boolean mergeable;
    private Boolean rebaseable;
    private String mergeableState;
    private GitHubSimpleUser mergedBy;
    private int comments;
    private int reviewComments;
    private boolean maintainerCanModify;
    private int commits;
    private int additions;
    private int deletions;
    private int changedFiles;

    private GitHubPullRequestBuilder() {}

    public static GitHubPullRequestBuilder builder() {
        return new GitHubPullRequestBuilder();
    }

    public static GitHubPullRequestBuilder builder(final GitHubPullRequest from) {
        return new GitHubPullRequestBuilder()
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

    public GitHubPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestBuilder diffUrl(final String diffUrl) {
        this.diffUrl = diffUrl;
        return this;
    }

    public GitHubPullRequestBuilder patchUrl(final String patchUrl) {
        this.patchUrl = patchUrl;
        return this;
    }

    public GitHubPullRequestBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubPullRequestBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubPullRequestBuilder reviewCommentsUrl(final String reviewCommentsUrl) {
        this.reviewCommentsUrl = reviewCommentsUrl;
        return this;
    }

    public GitHubPullRequestBuilder reviewCommentUrl(final String reviewCommentUrl) {
        this.reviewCommentUrl = reviewCommentUrl;
        return this;
    }

    public GitHubPullRequestBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubPullRequestBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestBuilder state(final GitHubPullRequestUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPullRequestBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestBuilder labels(final List<GitHubPullRequestLabelItem> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubPullRequestBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubPullRequestBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubPullRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubPullRequestBuilder requestedReviewers(final List<GitHubSimpleUser> requestedReviewers) {
        this.requestedReviewers = requestedReviewers;
        return this;
    }

    public GitHubPullRequestBuilder requestedTeams(final List<GitHubTeamSimple> requestedTeams) {
        this.requestedTeams = requestedTeams;
        return this;
    }

    public GitHubPullRequestBuilder head(final GitHubPullRequestBranchRef head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestBuilder base(final GitHubPullRequestBranchRef base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestBuilder links(final GitHubPullRequestSimpleLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestBuilder autoMerge(final GitHubAutoMerge autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubPullRequestBuilder stack(final GitHubPullRequestStack stack) {
        this.stack = stack;
        return this;
    }

    public GitHubPullRequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestBuilder merged(final boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubPullRequestBuilder mergeable(final Boolean mergeable) {
        this.mergeable = mergeable;
        return this;
    }

    public GitHubPullRequestBuilder rebaseable(final Boolean rebaseable) {
        this.rebaseable = rebaseable;
        return this;
    }

    public GitHubPullRequestBuilder mergeableState(final String mergeableState) {
        this.mergeableState = mergeableState;
        return this;
    }

    public GitHubPullRequestBuilder mergedBy(final GitHubSimpleUser mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitHubPullRequestBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubPullRequestBuilder reviewComments(final int reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubPullRequestBuilder maintainerCanModify(final boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubPullRequestBuilder commits(final int commits) {
        this.commits = commits;
        return this;
    }

    public GitHubPullRequestBuilder additions(final int additions) {
        this.additions = additions;
        return this;
    }

    public GitHubPullRequestBuilder deletions(final int deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubPullRequestBuilder changedFiles(final int changedFiles) {
        this.changedFiles = changedFiles;
        return this;
    }

    public GitHubPullRequest build() {
        return new GitHubPullRequest(url, id, nodeId, htmlUrl, diffUrl, patchUrl, issueUrl, commitsUrl, reviewCommentsUrl, reviewCommentUrl, commentsUrl, statusesUrl, number, state, locked, title, user, body, labels, milestone, activeLockReason, createdAt, updatedAt, closedAt, mergedAt, assignees, requestedReviewers, requestedTeams, head, base, links, authorAssociation, autoMerge, stack, draft, merged, mergeable, rebaseable, mergeableState, mergedBy, comments, reviewComments, maintainerCanModify, commits, additions, deletions, changedFiles);
    }
}
