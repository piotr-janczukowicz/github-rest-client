package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertSecretAuthor;

@Generated
public final class GitHubPublicMonitoringAlertAttributionBuilder {

    private GitHubPublicMonitoringAlertSecretAuthor secretAuthor;
    private String committerEmail;
    private GitHubPublicMonitoringAlertAttributionMethod method;
    private GitHubPublicMonitoringAlertAttributionCommit commit;
    private GitHubPublicMonitoringAlertAttributionWikiCommit wikiCommit;
    private GitHubPublicMonitoringAlertAttributionIssueTitle issueTitle;
    private GitHubPublicMonitoringAlertAttributionIssueBody issueBody;
    private GitHubPublicMonitoringAlertAttributionIssueComment issueComment;
    private GitHubPublicMonitoringAlertAttributionPullRequestTitle pullRequestTitle;
    private GitHubPublicMonitoringAlertAttributionPullRequestBody pullRequestBody;
    private GitHubPublicMonitoringAlertAttributionPullRequestComment pullRequestComment;
    private GitHubPublicMonitoringAlertAttributionPullRequestReviewComment pullRequestReviewComment;
    private GitHubPublicMonitoringAlertAttributionPullRequestReview pullRequestReview;
    private GitHubPublicMonitoringAlertLocation pullRequestTimelineComment;
    private GitHubPublicMonitoringAlertAttributionDiscussionTitle discussionTitle;
    private GitHubPublicMonitoringAlertAttributionDiscussionBody discussionBody;
    private GitHubPublicMonitoringAlertAttributionDiscussionComment discussionComment;
    private GitHubPublicMonitoringAlertLocation commitMetadata;
    private GitHubPublicMonitoringAlertLocation commitComment;
    private GitHubPublicMonitoringAlertLocation actionsLog;
    private GitHubPublicMonitoringAlertLocation gistBlob;

    private GitHubPublicMonitoringAlertAttributionBuilder() {}

    public static GitHubPublicMonitoringAlertAttributionBuilder builder() {
        return new GitHubPublicMonitoringAlertAttributionBuilder();
    }

    public static GitHubPublicMonitoringAlertAttributionBuilder builder(final GitHubPublicMonitoringAlertAttribution from) {
        return new GitHubPublicMonitoringAlertAttributionBuilder()
                .secretAuthor(from.secretAuthor())
                .committerEmail(from.committerEmail())
                .method(from.method())
                .commit(from.commit())
                .wikiCommit(from.wikiCommit())
                .issueTitle(from.issueTitle())
                .issueBody(from.issueBody())
                .issueComment(from.issueComment())
                .pullRequestTitle(from.pullRequestTitle())
                .pullRequestBody(from.pullRequestBody())
                .pullRequestComment(from.pullRequestComment())
                .pullRequestReviewComment(from.pullRequestReviewComment())
                .pullRequestReview(from.pullRequestReview())
                .pullRequestTimelineComment(from.pullRequestTimelineComment())
                .discussionTitle(from.discussionTitle())
                .discussionBody(from.discussionBody())
                .discussionComment(from.discussionComment())
                .commitMetadata(from.commitMetadata())
                .commitComment(from.commitComment())
                .actionsLog(from.actionsLog())
                .gistBlob(from.gistBlob());
    }

    public GitHubPublicMonitoringAlertAttributionBuilder secretAuthor(final GitHubPublicMonitoringAlertSecretAuthor secretAuthor) {
        this.secretAuthor = secretAuthor;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder method(final GitHubPublicMonitoringAlertAttributionMethod method) {
        this.method = method;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder commit(final GitHubPublicMonitoringAlertAttributionCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder wikiCommit(final GitHubPublicMonitoringAlertAttributionWikiCommit wikiCommit) {
        this.wikiCommit = wikiCommit;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder issueTitle(final GitHubPublicMonitoringAlertAttributionIssueTitle issueTitle) {
        this.issueTitle = issueTitle;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder issueBody(final GitHubPublicMonitoringAlertAttributionIssueBody issueBody) {
        this.issueBody = issueBody;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder issueComment(final GitHubPublicMonitoringAlertAttributionIssueComment issueComment) {
        this.issueComment = issueComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestTitle(final GitHubPublicMonitoringAlertAttributionPullRequestTitle pullRequestTitle) {
        this.pullRequestTitle = pullRequestTitle;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestBody(final GitHubPublicMonitoringAlertAttributionPullRequestBody pullRequestBody) {
        this.pullRequestBody = pullRequestBody;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestComment(final GitHubPublicMonitoringAlertAttributionPullRequestComment pullRequestComment) {
        this.pullRequestComment = pullRequestComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestReviewComment(final GitHubPublicMonitoringAlertAttributionPullRequestReviewComment pullRequestReviewComment) {
        this.pullRequestReviewComment = pullRequestReviewComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestReview(final GitHubPublicMonitoringAlertAttributionPullRequestReview pullRequestReview) {
        this.pullRequestReview = pullRequestReview;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder pullRequestTimelineComment(final GitHubPublicMonitoringAlertLocation pullRequestTimelineComment) {
        this.pullRequestTimelineComment = pullRequestTimelineComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder discussionTitle(final GitHubPublicMonitoringAlertAttributionDiscussionTitle discussionTitle) {
        this.discussionTitle = discussionTitle;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder discussionBody(final GitHubPublicMonitoringAlertAttributionDiscussionBody discussionBody) {
        this.discussionBody = discussionBody;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder discussionComment(final GitHubPublicMonitoringAlertAttributionDiscussionComment discussionComment) {
        this.discussionComment = discussionComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder commitMetadata(final GitHubPublicMonitoringAlertLocation commitMetadata) {
        this.commitMetadata = commitMetadata;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder commitComment(final GitHubPublicMonitoringAlertLocation commitComment) {
        this.commitComment = commitComment;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder actionsLog(final GitHubPublicMonitoringAlertLocation actionsLog) {
        this.actionsLog = actionsLog;
        return this;
    }

    public GitHubPublicMonitoringAlertAttributionBuilder gistBlob(final GitHubPublicMonitoringAlertLocation gistBlob) {
        this.gistBlob = gistBlob;
        return this;
    }

    public GitHubPublicMonitoringAlertAttribution build() {
        return new GitHubPublicMonitoringAlertAttribution(secretAuthor, committerEmail, method, commit, wikiCommit, issueTitle, issueBody, issueComment, pullRequestTitle, pullRequestBody, pullRequestComment, pullRequestReviewComment, pullRequestReview, pullRequestTimelineComment, discussionTitle, discussionBody, discussionComment, commitMetadata, commitComment, actionsLog, gistBlob);
    }
}
