package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueCommentMinimized;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueCommentPinnedComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubTimelineComment;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubTimelineEventBuilder {

    private Long id;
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
    private GitHubIssueEventMilestone milestone;
    private GitHubIssueEventRename rename;
    private GitHubSimpleUser reviewRequester;
    private GitHubTeam requestedTeam;
    private GitHubSimpleUser requestedReviewer;
    private GitHubIssueEventDismissedReview dismissedReview;
    private String lockReason;
    private GitHubIssueEventProjectCard projectCard;
    private String body;
    private String bodyText;
    private String bodyHtml;
    private String htmlUrl;
    private GitHubSimpleUser user;
    private Instant updatedAt;
    private String issueUrl;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubReactionRollup reactions;
    private GitHubIssueCommentPinnedComment pin;
    private GitHubIssueCommentMinimized minimized;
    private GitHubTimelineEventSource source;
    private String sha;
    private GitHubTimelineGitUser author;
    private GitHubTimelineGitUser committer;
    private String message;
    private GitHubTimelineCommitTree tree;
    private List<GitHubTimelineCommitParent> parents;
    private GitHubTimelineVerification verification;
    private String state;
    private String pullRequestUrl;
    private GitHubTimelineEventLinks links;
    private Instant submittedAt;
    private List<GitHubTimelineComment> comments;
    private GitHubSimpleUser assignee;
    private String stateReason;
    private GitHubIssueTypeWebhook issueType;
    private GitHubIssueTypeWebhook prevIssueType;
    private GitHubIssueReference subIssue;
    private GitHubIssueReference parentIssue;
    private GitHubIssueReference blockedBy;
    private GitHubIssueReference blocking;

    private GitHubTimelineEventBuilder() {}

    public static GitHubTimelineEventBuilder builder() {
        return new GitHubTimelineEventBuilder();
    }

    public static GitHubTimelineEventBuilder builder(final GitHubTimelineEvent from) {
        return new GitHubTimelineEventBuilder()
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
                .milestone(from.milestone())
                .rename(from.rename())
                .reviewRequester(from.reviewRequester())
                .requestedTeam(from.requestedTeam())
                .requestedReviewer(from.requestedReviewer())
                .dismissedReview(from.dismissedReview())
                .lockReason(from.lockReason())
                .projectCard(from.projectCard())
                .body(from.body())
                .bodyText(from.bodyText())
                .bodyHtml(from.bodyHtml())
                .htmlUrl(from.htmlUrl())
                .user(from.user())
                .updatedAt(from.updatedAt())
                .issueUrl(from.issueUrl())
                .authorAssociation(from.authorAssociation())
                .reactions(from.reactions())
                .pin(from.pin())
                .minimized(from.minimized())
                .source(from.source())
                .sha(from.sha())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .tree(from.tree())
                .parents(from.parents())
                .verification(from.verification())
                .state(from.state())
                .pullRequestUrl(from.pullRequestUrl())
                .links(from.links())
                .submittedAt(from.submittedAt())
                .comments(from.comments())
                .assignee(from.assignee())
                .stateReason(from.stateReason())
                .issueType(from.issueType())
                .prevIssueType(from.prevIssueType())
                .subIssue(from.subIssue())
                .parentIssue(from.parentIssue())
                .blockedBy(from.blockedBy())
                .blocking(from.blocking());
    }

    public GitHubTimelineEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubTimelineEventBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTimelineEventBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTimelineEventBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubTimelineEventBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubTimelineEventBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubTimelineEventBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubTimelineEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubTimelineEventBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubTimelineEventBuilder label(final GitHubIssueEventLabel label) {
        this.label = label;
        return this;
    }

    public GitHubTimelineEventBuilder intent(final GitHubIssueEventIntent intent) {
        this.intent = intent;
        return this;
    }

    public GitHubTimelineEventBuilder milestone(final GitHubIssueEventMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubTimelineEventBuilder rename(final GitHubIssueEventRename rename) {
        this.rename = rename;
        return this;
    }

    public GitHubTimelineEventBuilder reviewRequester(final GitHubSimpleUser reviewRequester) {
        this.reviewRequester = reviewRequester;
        return this;
    }

    public GitHubTimelineEventBuilder requestedTeam(final GitHubTeam requestedTeam) {
        this.requestedTeam = requestedTeam;
        return this;
    }

    public GitHubTimelineEventBuilder requestedReviewer(final GitHubSimpleUser requestedReviewer) {
        this.requestedReviewer = requestedReviewer;
        return this;
    }

    public GitHubTimelineEventBuilder dismissedReview(final GitHubIssueEventDismissedReview dismissedReview) {
        this.dismissedReview = dismissedReview;
        return this;
    }

    public GitHubTimelineEventBuilder lockReason(final String lockReason) {
        this.lockReason = lockReason;
        return this;
    }

    public GitHubTimelineEventBuilder projectCard(final GitHubIssueEventProjectCard projectCard) {
        this.projectCard = projectCard;
        return this;
    }

    public GitHubTimelineEventBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubTimelineEventBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubTimelineEventBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubTimelineEventBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTimelineEventBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubTimelineEventBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubTimelineEventBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubTimelineEventBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubTimelineEventBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubTimelineEventBuilder pin(final GitHubIssueCommentPinnedComment pin) {
        this.pin = pin;
        return this;
    }

    public GitHubTimelineEventBuilder minimized(final GitHubIssueCommentMinimized minimized) {
        this.minimized = minimized;
        return this;
    }

    public GitHubTimelineEventBuilder source(final GitHubTimelineEventSource source) {
        this.source = source;
        return this;
    }

    public GitHubTimelineEventBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubTimelineEventBuilder author(final GitHubTimelineGitUser author) {
        this.author = author;
        return this;
    }

    public GitHubTimelineEventBuilder committer(final GitHubTimelineGitUser committer) {
        this.committer = committer;
        return this;
    }

    public GitHubTimelineEventBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubTimelineEventBuilder tree(final GitHubTimelineCommitTree tree) {
        this.tree = tree;
        return this;
    }

    public GitHubTimelineEventBuilder parents(final List<GitHubTimelineCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public GitHubTimelineEventBuilder verification(final GitHubTimelineVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubTimelineEventBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubTimelineEventBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubTimelineEventBuilder links(final GitHubTimelineEventLinks links) {
        this.links = links;
        return this;
    }

    public GitHubTimelineEventBuilder submittedAt(final Instant submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    public GitHubTimelineEventBuilder comments(final List<GitHubTimelineComment> comments) {
        this.comments = comments;
        return this;
    }

    public GitHubTimelineEventBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubTimelineEventBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubTimelineEventBuilder issueType(final GitHubIssueTypeWebhook issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubTimelineEventBuilder prevIssueType(final GitHubIssueTypeWebhook prevIssueType) {
        this.prevIssueType = prevIssueType;
        return this;
    }

    public GitHubTimelineEventBuilder subIssue(final GitHubIssueReference subIssue) {
        this.subIssue = subIssue;
        return this;
    }

    public GitHubTimelineEventBuilder parentIssue(final GitHubIssueReference parentIssue) {
        this.parentIssue = parentIssue;
        return this;
    }

    public GitHubTimelineEventBuilder blockedBy(final GitHubIssueReference blockedBy) {
        this.blockedBy = blockedBy;
        return this;
    }

    public GitHubTimelineEventBuilder blocking(final GitHubIssueReference blocking) {
        this.blocking = blocking;
        return this;
    }

    public GitHubTimelineEvent build() {
        return new GitHubTimelineEvent(id, nodeId, url, actor, event, commitId, commitUrl, createdAt, performedViaGithubApp, label, intent, milestone, rename, reviewRequester, requestedTeam, requestedReviewer, dismissedReview, lockReason, projectCard, body, bodyText, bodyHtml, htmlUrl, user, updatedAt, issueUrl, authorAssociation, reactions, pin, minimized, source, sha, author, committer, message, tree, parents, verification, state, pullRequestUrl, links, submittedAt, comments, assignee, stateReason, issueType, prevIssueType, subIssue, parentIssue, blockedBy, blocking);
    }
}
