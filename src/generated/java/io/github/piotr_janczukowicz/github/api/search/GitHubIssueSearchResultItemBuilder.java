package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueDependenciesSummary;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueFieldValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubMilestone;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubSubIssuesSummary;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueSearchResultItemBuilder {

    private GitHubIssueSearchResultItemStatus status;
    private String url;
    private String repositoryUrl;
    private String labelsUrl;
    private String commentsUrl;
    private String eventsUrl;
    private String htmlUrl;
    private long id;
    private String nodeId;
    private int number;
    private String title;
    private boolean locked;
    private String activeLockReason;
    private List<GitHubSimpleUser> assignees;
    private GitHubSimpleUser user;
    private List<GitHubIssueSearchResultItemLabel> labels;
    private GitHubSubIssuesSummary subIssuesSummary;
    private String parentIssueUrl;
    private GitHubIssueDependenciesSummary issueDependenciesSummary;
    private List<GitHubIssueFieldValue> issueFieldValues;
    private GitHubIssueState state;
    private String stateReason;
    private GitHubMilestone milestone;
    private int comments;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private List<GitHubSearchTextMatchItem> textMatches;
    private GitHubIssueSearchResultItemPullRequest pullRequest;
    private String body;
    private double score;
    private GitHubAuthorAssociation authorAssociation;
    private Boolean draft;
    private GitHubRepository repository;
    private String bodyHtml;
    private String bodyText;
    private String timelineUrl;
    private GitHubIssueType type;
    private GitHubIntegration performedViaGithubApp;
    private GitHubIssueComment pinnedComment;
    private GitHubReactionRollup reactions;

    private GitHubIssueSearchResultItemBuilder() {}

    public static GitHubIssueSearchResultItemBuilder builder() {
        return new GitHubIssueSearchResultItemBuilder();
    }

    public static GitHubIssueSearchResultItemBuilder builder(final GitHubIssueSearchResultItem from) {
        return new GitHubIssueSearchResultItemBuilder()
                .status(from.status())
                .url(from.url())
                .repositoryUrl(from.repositoryUrl())
                .labelsUrl(from.labelsUrl())
                .commentsUrl(from.commentsUrl())
                .eventsUrl(from.eventsUrl())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .number(from.number())
                .title(from.title())
                .locked(from.locked())
                .activeLockReason(from.activeLockReason())
                .assignees(from.assignees())
                .user(from.user())
                .labels(from.labels())
                .subIssuesSummary(from.subIssuesSummary())
                .parentIssueUrl(from.parentIssueUrl())
                .issueDependenciesSummary(from.issueDependenciesSummary())
                .issueFieldValues(from.issueFieldValues())
                .state(from.state())
                .stateReason(from.stateReason())
                .milestone(from.milestone())
                .comments(from.comments())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .textMatches(from.textMatches())
                .pullRequest(from.pullRequest())
                .body(from.body())
                .score(from.score())
                .authorAssociation(from.authorAssociation())
                .draft(from.draft())
                .repository(from.repository())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText())
                .timelineUrl(from.timelineUrl())
                .type(from.type())
                .performedViaGithubApp(from.performedViaGithubApp())
                .pinnedComment(from.pinnedComment())
                .reactions(from.reactions());
    }

    public GitHubIssueSearchResultItemBuilder status(final GitHubIssueSearchResultItemStatus status) {
        this.status = status;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder labels(final List<GitHubIssueSearchResultItemLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder subIssuesSummary(final GitHubSubIssuesSummary subIssuesSummary) {
        this.subIssuesSummary = subIssuesSummary;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder parentIssueUrl(final String parentIssueUrl) {
        this.parentIssueUrl = parentIssueUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder issueDependenciesSummary(final GitHubIssueDependenciesSummary issueDependenciesSummary) {
        this.issueDependenciesSummary = issueDependenciesSummary;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder issueFieldValues(final List<GitHubIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder state(final GitHubIssueState state) {
        this.state = state;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder milestone(final GitHubMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder pullRequest(final GitHubIssueSearchResultItemPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder repository(final GitHubRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder type(final GitHubIssueType type) {
        this.type = type;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder pinnedComment(final GitHubIssueComment pinnedComment) {
        this.pinnedComment = pinnedComment;
        return this;
    }

    public GitHubIssueSearchResultItemBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubIssueSearchResultItem build() {
        return new GitHubIssueSearchResultItem(status, url, repositoryUrl, labelsUrl, commentsUrl, eventsUrl, htmlUrl, id, nodeId, number, title, locked, activeLockReason, assignees, user, labels, subIssuesSummary, parentIssueUrl, issueDependenciesSummary, issueFieldValues, state, stateReason, milestone, comments, createdAt, updatedAt, closedAt, textMatches, pullRequest, body, score, authorAssociation, draft, repository, bodyHtml, bodyText, timelineUrl, type, performedViaGithubApp, pinnedComment, reactions);
    }
}
