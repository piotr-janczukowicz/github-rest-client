package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import io.github.piotr_janczukowicz.json.PresenceUnion;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubSecretScanningLocationCommit.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationWikiCommit.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationIssueTitle.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationIssueBody.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationIssueComment.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationDiscussionTitle.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationDiscussionBody.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationDiscussionComment.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestTitle.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestBody.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestComment.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestReview.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationPullRequestReviewComment.class),
    @JsonSubTypes.Type(GitHubSecretScanningLocationActionsLog.class)
})
@PresenceUnion(
        keys = {
            @PresenceUnion.Key(name = "blob_url", type = GitHubSecretScanningLocationCommit.class),
            @PresenceUnion.Key(name = "page_url", type = GitHubSecretScanningLocationWikiCommit.class),
            @PresenceUnion.Key(name = "issue_title_url", type = GitHubSecretScanningLocationIssueTitle.class),
            @PresenceUnion.Key(name = "issue_body_url", type = GitHubSecretScanningLocationIssueBody.class),
            @PresenceUnion.Key(name = "issue_comment_url", type = GitHubSecretScanningLocationIssueComment.class),
            @PresenceUnion.Key(name = "discussion_title_url", type = GitHubSecretScanningLocationDiscussionTitle.class),
            @PresenceUnion.Key(name = "discussion_body_url", type = GitHubSecretScanningLocationDiscussionBody.class),
            @PresenceUnion.Key(
                    name = "discussion_comment_url",
                    type = GitHubSecretScanningLocationDiscussionComment.class),
            @PresenceUnion.Key(
                    name = "pull_request_title_url",
                    type = GitHubSecretScanningLocationPullRequestTitle.class),
            @PresenceUnion.Key(
                    name = "pull_request_body_url",
                    type = GitHubSecretScanningLocationPullRequestBody.class),
            @PresenceUnion.Key(
                    name = "pull_request_comment_url",
                    type = GitHubSecretScanningLocationPullRequestComment.class),
            @PresenceUnion.Key(
                    name = "pull_request_review_url",
                    type = GitHubSecretScanningLocationPullRequestReview.class),
            @PresenceUnion.Key(
                    name = "pull_request_review_comment_url",
                    type = GitHubSecretScanningLocationPullRequestReviewComment.class),
            @PresenceUnion.Key(name = "workflow_run_id", type = GitHubSecretScanningLocationActionsLog.class),
            @PresenceUnion.Key(name = "job_id", type = GitHubSecretScanningLocationActionsLog.class)
        },
        fallback = GitHubSecretScanningLocationActionsLog.class,
        fallbackRequires = {"end_column", "end_line", "path", "start_column", "start_line"},
        unknown = GitHubSecretScanningFirstDetectedLocationUnknown.class)
public sealed interface GitHubSecretScanningFirstDetectedLocation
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
                GitHubSecretScanningFirstDetectedLocationUnknown {}
