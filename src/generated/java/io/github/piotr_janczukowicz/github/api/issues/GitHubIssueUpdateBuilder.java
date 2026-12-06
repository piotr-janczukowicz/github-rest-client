package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssuePullRequest;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubSubIssuesSummary;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueUpdateBuilder {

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
    private GitHubIssueUpdateSuggestions suggestions;

    private GitHubIssueUpdateBuilder() {}

    public static GitHubIssueUpdateBuilder builder() {
        return new GitHubIssueUpdateBuilder();
    }

    public static GitHubIssueUpdateBuilder builder(final GitHubIssueUpdate from) {
        return new GitHubIssueUpdateBuilder()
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
                .issueFieldValues(from.issueFieldValues())
                .suggestions(from.suggestions());
    }

    public GitHubIssueUpdateBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueUpdateBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueUpdateBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueUpdateBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubIssueUpdateBuilder state(final GitHubIssueState state) {
        this.state = state;
        return this;
    }

    public GitHubIssueUpdateBuilder status(final GitHubIssueStatus status) {
        this.status = status;
        return this;
    }

    public GitHubIssueUpdateBuilder stateReason(final GitHubIssueStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueUpdateBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubIssueUpdateBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubIssueUpdateBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubIssueUpdateBuilder labels(final List<GitHubIssueLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueUpdateBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubIssueUpdateBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueUpdateBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubIssueUpdateBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubIssueUpdateBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubIssueUpdateBuilder pullRequest(final GitHubIssuePullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubIssueUpdateBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubIssueUpdateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueUpdateBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueUpdateBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubIssueUpdateBuilder closedBy(final GitHubSimpleUser closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitHubIssueUpdateBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubIssueUpdateBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubIssueUpdateBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder type(final GitHubIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubIssueUpdateBuilder repository(final GitHubRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubIssueUpdateBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueUpdateBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubIssueUpdateBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubIssueUpdateBuilder subIssuesSummary(final GitHubSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubIssueUpdateBuilder parentIssueUrl(final String parentIssueUrl) {
        this.parentIssueUrl = parentIssueUrl;
        return this;
    }

    public GitHubIssueUpdateBuilder pinnedComment(final GitHubIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubIssueUpdateBuilder issueDependenciesSummary(final GitHubIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubIssueUpdateBuilder issueFieldValues(final List<GitHubIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubIssueUpdateBuilder suggestions(final GitHubIssueUpdateSuggestions suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitHubIssueUpdate build() {
        return new GitHubIssueUpdate(id, nodeId, url, repositoryUrl, labelsUrl, commentsUrl, eventsUrl, htmlUrl, number, state, status, stateReason, title, body, user, labels, assignees, milestone, locked, activeLockReason, comments, pullRequest, closedAt, createdAt, updatedAt, draft, closedBy, bodyHtml, bodyText, timelineUrl, type, repository, performedViaGithubApp, authorAssociation, reactions, subIssuesSummary, parentIssueUrl, pinnedComment, issueDependenciesSummary, issueFieldValues, suggestions);
    }
}
