package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;

@Generated
public final class GitHubIssueEventForIssueBuilder {

    private long id;
    private String nodeId;
    private String url;
    private GitHubSimpleUser actor;
    private String event;
    private String commitId;
    private String commitUrl;
    private Instant createdAt;
    private GitHubIntegration performedViaGithubApp;
    private GitHubIssueEventLabel label;
    private GitHubIssueEventIntent intent;
    private GitHubSimpleUser assignee;
    private GitHubSimpleUser assigner;
    private GitHubIssueEventMilestone milestone;
    private GitHubIssueEventRename rename;
    private GitHubSimpleUser reviewRequester;
    private GitHubTeam requestedTeam;
    private GitHubSimpleUser requestedReviewer;
    private GitHubIssueEventDismissedReview dismissedReview;
    private String lockReason;
    private GitHubIssueEventProjectCard projectCard;
    private GitHubIssueTypeWebhook issueType;
    private GitHubIssueTypeWebhook prevIssueType;
    private GitHubIssueReference subIssue;
    private GitHubIssueReference parentIssue;
    private GitHubIssueReference blockedBy;
    private GitHubIssueReference blocking;

    private GitHubIssueEventForIssueBuilder() {}

    public static GitHubIssueEventForIssueBuilder builder() {
        return new GitHubIssueEventForIssueBuilder();
    }

    public static GitHubIssueEventForIssueBuilder builder(final GitHubIssueEventForIssue from) {
        return new GitHubIssueEventForIssueBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .actor(from.actor())
                .event(from.event())
                .commitId(from.commitId())
                .commitUrl(from.commitUrl())
                .createdAt(from.createdAt())
                .performedViaGithubApp(from.performedViaGithubApp())
                .label(from.label())
                .intent(from.intent())
                .assignee(from.assignee())
                .assigner(from.assigner())
                .milestone(from.milestone())
                .rename(from.rename())
                .reviewRequester(from.reviewRequester())
                .requestedTeam(from.requestedTeam())
                .requestedReviewer(from.requestedReviewer())
                .dismissedReview(from.dismissedReview())
                .lockReason(from.lockReason())
                .projectCard(from.projectCard())
                .issueType(from.issueType())
                .prevIssueType(from.prevIssueType())
                .subIssue(from.subIssue())
                .parentIssue(from.parentIssue())
                .blockedBy(from.blockedBy())
                .blocking(from.blocking());
    }

    public GitHubIssueEventForIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueEventForIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueEventForIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueEventForIssueBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubIssueEventForIssueBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubIssueEventForIssueBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubIssueEventForIssueBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubIssueEventForIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueEventForIssueBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueEventForIssueBuilder label(final GitHubIssueEventLabel label) {
        this.label = label;
        return this;
    }

    public GitHubIssueEventForIssueBuilder intent(final GitHubIssueEventIntent intent) {
        this.intent = intent;
        return this;
    }

    public GitHubIssueEventForIssueBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubIssueEventForIssueBuilder assigner(final GitHubSimpleUser assigner) {
        this.assigner = assigner;
        return this;
    }

    public GitHubIssueEventForIssueBuilder milestone(final GitHubIssueEventMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueEventForIssueBuilder rename(final GitHubIssueEventRename rename) {
        this.rename = rename;
        return this;
    }

    public GitHubIssueEventForIssueBuilder reviewRequester(final GitHubSimpleUser reviewRequester) {
        this.reviewRequester = reviewRequester;
        return this;
    }

    public GitHubIssueEventForIssueBuilder requestedTeam(final GitHubTeam requestedTeam) {
        this.requestedTeam = requestedTeam;
        return this;
    }

    public GitHubIssueEventForIssueBuilder requestedReviewer(final GitHubSimpleUser requestedReviewer) {
        this.requestedReviewer = requestedReviewer;
        return this;
    }

    public GitHubIssueEventForIssueBuilder dismissedReview(final GitHubIssueEventDismissedReview dismissedReview) {
        this.dismissedReview = dismissedReview;
        return this;
    }

    public GitHubIssueEventForIssueBuilder lockReason(final String lockReason) {
        this.lockReason = lockReason;
        return this;
    }

    public GitHubIssueEventForIssueBuilder projectCard(final GitHubIssueEventProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubIssueEventForIssueBuilder issueType(final GitHubIssueTypeWebhook issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubIssueEventForIssueBuilder prevIssueType(final GitHubIssueTypeWebhook prevIssueType) {
        this.prevIssueType = prevIssueType;
        return this;
    }

    public GitHubIssueEventForIssueBuilder subIssue(final GitHubIssueReference subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubIssueEventForIssueBuilder parentIssue(final GitHubIssueReference parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubIssueEventForIssueBuilder blockedBy(final GitHubIssueReference blockedBy) {
        this.blockedBy = blockedBy;
        return this;
    }

    public GitHubIssueEventForIssueBuilder blocking(final GitHubIssueReference blocking) {
        this.blocking = blocking;
        return this;
    }

    public GitHubIssueEventForIssue build() {
        return new GitHubIssueEventForIssue(id, nodeId, url, actor, event, commitId, commitUrl, createdAt, performedViaGithubApp, label, intent, assignee, assigner, milestone, rename, reviewRequester, requestedTeam, requestedReviewer, dismissedReview, lockReason, projectCard, issueType, prevIssueType, subIssue, parentIssue, blockedBy, blocking);
    }
}
