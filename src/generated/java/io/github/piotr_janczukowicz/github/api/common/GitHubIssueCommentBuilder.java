package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueCommentBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String body;
    private String bodyText;
    private String bodyHtml;
    private String htmlUrl;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private String issueUrl;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubIntegration performedViaGithubApp;
    private GitHubReactionRollup reactions;
    private GitHubIssueCommentPinnedComment pin;
    private GitHubIssueCommentMinimized minimized;

    private GitHubIssueCommentBuilder() {}

    public static GitHubIssueCommentBuilder builder() {
        return new GitHubIssueCommentBuilder();
    }

    public static GitHubIssueCommentBuilder builder(final GitHubIssueComment from) {
        return new GitHubIssueCommentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .body(from.body())
                .bodyText(from.bodyText())
                .bodyHtml(from.bodyHtml())
                .htmlUrl(from.htmlUrl())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .issueUrl(from.issueUrl())
                .authorAssociation(from.authorAssociation())
                .performedViaGithubApp(from.performedViaGithubApp())
                .reactions(from.reactions())
                .pin(from.pin())
                .minimized(from.minimized());
    }

    public GitHubIssueCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubIssueCommentBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubIssueCommentBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubIssueCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubIssueCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueCommentBuilder issueUrl(final String issueUrl) {
        this.issueUrl = issueUrl;
        return this;
    }

    public GitHubIssueCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubIssueCommentBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubIssueCommentBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubIssueCommentBuilder pin(final GitHubIssueCommentPinnedComment pin) {
        this.pin = pin;
        return this;
    }

    public GitHubIssueCommentBuilder minimized(final GitHubIssueCommentMinimized minimized) {
        this.minimized = minimized;
        return this;
    }

    public GitHubIssueComment build() {
        return new GitHubIssueComment(id, nodeId, url, body, bodyText, bodyHtml, htmlUrl, user, createdAt, updatedAt, issueUrl, authorAssociation, performedViaGithubApp, reactions, pin, minimized);
    }
}
