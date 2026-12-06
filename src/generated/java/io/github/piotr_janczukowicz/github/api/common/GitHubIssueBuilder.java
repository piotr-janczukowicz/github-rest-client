package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String repositoryUrl;
    private String labelsUrl;
    private String commentsUrl;
    private String eventsUrl;
    private String htmlUrl;
    private int number;
    private GitHubIssueState state;
    private GitHubIssueStatus status;
    private GitHubIssueStateReason stateReason;
    private String title;
    private String body;
    private GitHubSimpleUser user;
    private List<GitHubIssueLabel> labels;
    private List<GitHubSimpleUser> assignees;
    private GitHubMilestone milestone;
    private boolean locked;
    private String activeLockReason;
    private int comments;
    private GitHubIssuePullRequest pullRequest;
    private Instant closedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean draft;
    private GitHubSimpleUser closedBy;
    private String bodyHtml;
    private String bodyText;
    private String timelineUrl;
    private GitHubIssueType type;
    private GitHubRepository repository;
    private GitHubIntegration performedViaGithubApp;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubReactionRollup reactions;
    private GitHubSubIssuesSummary subIssuesSummary;
    private String parentIssueUrl;
    private GitHubIssueComment pinnedComment;
    private GitHubIssueDependenciesSummary issueDependenciesSummary;
    private List<GitHubIssueFieldValue> issueFieldValues;

    private GitHubIssueBuilder() {}

    public static GitHubIssueBuilder builder() {
        return new GitHubIssueBuilder();
    }

    public static GitHubIssueBuilder builder(final GitHubIssue from) {
        return new GitHubIssueBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .repositoryUrl(from.repositoryUrl())
                .labelsUrl(from.labelsUrl())
                .commentsUrl(from.commentsUrl())
                .eventsUrl(from.eventsUrl())
                .htmlUrl(from.htmlUrl())
                .number(from.number())
                .state(from.state())
                .status(from.status())
                .stateReason(from.stateReason())
                .title(from.title())
                .body(from.body())
                .user(from.user())
                .labels(from.labels())
                .assignees(from.assignees())
                .milestone(from.milestone())
                .locked(from.locked())
                .activeLockReason(from.activeLockReason())
                .comments(from.comments())
                .pullRequest(from.pullRequest())
                .closedAt(from.closedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .draft(from.draft())
                .closedBy(from.closedBy())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText())
                .timelineUrl(from.timelineUrl())
                .type(from.type())
                .repository(from.repository())
                .performedViaGithubApp(from.performedViaGithubApp())
                .authorAssociation(from.authorAssociation())
                .reactions(from.reactions())
                .subIssuesSummary(from.subIssuesSummary())
                .parentIssueUrl(from.parentIssueUrl())
                .pinnedComment(from.pinnedComment())
                .issueDependenciesSummary(from.issueDependenciesSummary())
                .issueFieldValues(from.issueFieldValues());
    }

    public GitHubIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubIssueBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubIssueBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubIssueBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubIssueBuilder state(final GitHubIssueState state) {
        this.state = state;
        return this;
    }

    public GitHubIssueBuilder status(final GitHubIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubIssueBuilder stateReason(final GitHubIssueStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubIssueBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubIssueBuilder labels(final List<GitHubIssueLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubIssueBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubIssueBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubIssueBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubIssueBuilder pullRequest(final GitHubIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubIssueBuilder closedBy(final GitHubSimpleUser closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitHubIssueBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubIssueBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubIssueBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubIssueBuilder type(final GitHubIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubIssueBuilder repository(final GitHubRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubIssueBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubIssueBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubIssueBuilder subIssuesSummary(final GitHubSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubIssueBuilder parentIssueUrl(final String parentIssueUrl) {
        this.parentIssueUrl = parentIssueUrl;
        return this;
    }

    public GitHubIssueBuilder pinnedComment(final GitHubIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubIssueBuilder issueDependenciesSummary(final GitHubIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubIssueBuilder issueFieldValues(final List<GitHubIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubIssue build() {
        return new GitHubIssue(id, nodeId, url, repositoryUrl, labelsUrl, commentsUrl, eventsUrl, htmlUrl, number, state, status, stateReason, title, body, user, labels, assignees, milestone, locked, activeLockReason, comments, pullRequest, closedAt, createdAt, updatedAt, draft, closedBy, bodyHtml, bodyText, timelineUrl, type, repository, performedViaGithubApp, authorAssociation, reactions, subIssuesSummary, parentIssueUrl, pinnedComment, issueDependenciesSummary, issueFieldValues);
    }
}
