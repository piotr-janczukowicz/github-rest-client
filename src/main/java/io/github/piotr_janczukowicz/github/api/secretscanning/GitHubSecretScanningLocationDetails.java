package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonSubTypes;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationCommit.class, name = "commit"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationWikiCommit.class, name = "wiki_commit"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationIssueTitle.class, name = "issue_title"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationIssueBody.class, name = "issue_body"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationIssueComment.class, name = "issue_comment"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationDiscussionTitle.class, name = "discussion_title"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationDiscussionBody.class, name = "discussion_body"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationDiscussionComment.class, name = "discussion_comment"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationPullRequestTitle.class, name = "pull_request_title"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationPullRequestBody.class, name = "pull_request_body"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationPullRequestComment.class, name = "pull_request_comment"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationPullRequestReview.class, name = "pull_request_review"),
    @JsonSubTypes.Type(
            value = GitHubSecretScanningLocationPullRequestReviewComment.class,
            name = "pull_request_review_comment"),
    @JsonSubTypes.Type(value = GitHubSecretScanningLocationActionsLog.class, name = "actions_log")
})
public sealed interface GitHubSecretScanningLocationDetails
        permits GitHubSecretScanningLocationCommit,
                GitHubSecretScanningLocationWikiCommit,
                GitHubSecretScanningLocationIssueTitle,
                GitHubSecretScanningLocationIssueBody,
                GitHubSecretScanningLocationIssueComment,
                GitHubSecretScanningLocationDiscussionTitle,
                GitHubSecretScanningLocationDiscussionBody,
                GitHubSecretScanningLocationDiscussionComment,
                GitHubSecretScanningLocationPullRequestTitle,
                GitHubSecretScanningLocationPullRequestBody,
                GitHubSecretScanningLocationPullRequestComment,
                GitHubSecretScanningLocationPullRequestReview,
                GitHubSecretScanningLocationPullRequestReviewComment,
                GitHubSecretScanningLocationActionsLog,
                GitHubSecretScanningLocationDetailsUnknown {}
