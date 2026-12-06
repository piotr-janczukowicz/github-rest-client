package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;

@Generated
public final class GitHubIssueEventBuilder {

    private long id;
    private String nodeId;
    private String url;
    private GitHubSimpleUser actor;
    private String event;
    private String commitId;
    private String commitUrl;
    private Instant createdAt;
    private GitHubIssue issue;
    private GitHubIssueEventLabel label;
    private GitHubSimpleUser assignee;
    private GitHubSimpleUser assigner;
    private GitHubSimpleUser reviewRequester;
    private GitHubSimpleUser requestedReviewer;
    private GitHubTeam requestedTeam;
    private GitHubIssueEventDismissedReview dismissedReview;
    private GitHubIssueEventMilestone milestone;
    private GitHubIssueEventProjectCard projectCard;
    private GitHubIssueEventRename rename;
    private GitHubIssueTypeWebhook issueType;
    private GitHubIssueTypeWebhook prevIssueType;
    private GitHubIssueReference subIssue;
    private GitHubIssueReference parentIssue;
    private GitHubIssueReference blockedBy;
    private GitHubIssueReference blocking;
    private GitHubIssueEventIntent intent;
    private GitHubAuthorAssociation authorAssociation;
    private String lockReason;
    private GitHubIntegration performedViaGithubApp;

    private GitHubIssueEventBuilder() {}

    public static GitHubIssueEventBuilder builder() {
        return new GitHubIssueEventBuilder();
    }

    public static GitHubIssueEventBuilder builder(final GitHubIssueEvent from) {
        return new GitHubIssueEventBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .actor(from.actor())
                .event(from.event())
                .commitId(from.commitId())
                .commitUrl(from.commitUrl())
                .createdAt(from.createdAt())
                .issue(from.issue())
                .label(from.label())
                .assignee(from.assignee())
                .assigner(from.assigner())
                .reviewRequester(from.reviewRequester())
                .requestedReviewer(from.requestedReviewer())
                .requestedTeam(from.requestedTeam())
                .dismissedReview(from.dismissedReview())
                .milestone(from.milestone())
                .projectCard(from.projectCard())
                .rename(from.rename())
                .issueType(from.issueType())
                .prevIssueType(from.prevIssueType())
                .subIssue(from.subIssue())
                .parentIssue(from.parentIssue())
                .blockedBy(from.blockedBy())
                .blocking(from.blocking())
                .intent(from.intent())
                .authorAssociation(from.authorAssociation())
                .lockReason(from.lockReason())
                .performedViaGithubApp(from.performedViaGithubApp());
    }

    public GitHubIssueEventBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueEventBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueEventBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueEventBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubIssueEventBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubIssueEventBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubIssueEventBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubIssueEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueEventBuilder issue(final GitHubIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubIssueEventBuilder label(final GitHubIssueEventLabel label) {
        this.label = label;
        return this;
    }

    public GitHubIssueEventBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubIssueEventBuilder assigner(final GitHubSimpleUser assigner) {
        this.assigner = assigner;
        return this;
    }

    public GitHubIssueEventBuilder reviewRequester(final GitHubSimpleUser reviewRequester) {
        this.reviewRequester = reviewRequester;
        return this;
    }

    public GitHubIssueEventBuilder requestedReviewer(final GitHubSimpleUser requestedReviewer) {
        this.requestedReviewer = requestedReviewer;
        return this;
    }

    public GitHubIssueEventBuilder requestedTeam(final GitHubTeam requestedTeam) {
        this.requestedTeam = requestedTeam;
        return this;
    }

    public GitHubIssueEventBuilder dismissedReview(final GitHubIssueEventDismissedReview dismissedReview) {
        this.dismissedReview = dismissedReview;
        return this;
    }

    public GitHubIssueEventBuilder milestone(final GitHubIssueEventMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueEventBuilder projectCard(final GitHubIssueEventProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubIssueEventBuilder rename(final GitHubIssueEventRename rename) {
        this.rename = rename;
        return this;
    }

    public GitHubIssueEventBuilder issueType(final GitHubIssueTypeWebhook issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubIssueEventBuilder prevIssueType(final GitHubIssueTypeWebhook prevIssueType) {
        this.prevIssueType = prevIssueType;
        return this;
    }

    public GitHubIssueEventBuilder subIssue(final GitHubIssueReference subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubIssueEventBuilder parentIssue(final GitHubIssueReference parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubIssueEventBuilder blockedBy(final GitHubIssueReference blockedBy) {
        this.blockedBy = blockedBy;
        return this;
    }

    public GitHubIssueEventBuilder blocking(final GitHubIssueReference blocking) {
        this.blocking = blocking;
        return this;
    }

    public GitHubIssueEventBuilder intent(final GitHubIssueEventIntent intent) {
        this.intent = intent;
        return this;
    }

    public GitHubIssueEventBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubIssueEventBuilder lockReason(final String lockReason) {
        this.lockReason = lockReason;
        return this;
    }

    public GitHubIssueEventBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueEvent build() {
        return new GitHubIssueEvent(id, nodeId, url, actor, event, commitId, commitUrl, createdAt, issue, label, assignee, assigner, reviewRequester, requestedReviewer, requestedTeam, dismissedReview, milestone, projectCard, rename, issueType, prevIssueType, subIssue, parentIssue, blockedBy, blocking, intent, authorAssociation, lockReason, performedViaGithubApp);
    }
}
