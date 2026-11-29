package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonSubTypes;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubCreateEvent.class, name = "CreateEvent"),
    @JsonSubTypes.Type(value = GitHubDeleteEvent.class, name = "DeleteEvent"),
    @JsonSubTypes.Type(value = GitHubDiscussionEvent.class, name = "DiscussionEvent"),
    @JsonSubTypes.Type(value = GitHubIssuesEvent.class, name = "IssuesEvent"),
    @JsonSubTypes.Type(value = GitHubIssueCommentEvent.class, name = "IssueCommentEvent"),
    @JsonSubTypes.Type(value = GitHubForkEvent.class, name = "ForkEvent"),
    @JsonSubTypes.Type(value = GitHubGollumEvent.class, name = "GollumEvent"),
    @JsonSubTypes.Type(value = GitHubMemberEvent.class, name = "MemberEvent"),
    @JsonSubTypes.Type(value = GitHubPublicEvent.class, name = "PublicEvent"),
    @JsonSubTypes.Type(value = GitHubPushEvent.class, name = "PushEvent"),
    @JsonSubTypes.Type(value = GitHubPullRequestEvent.class, name = "PullRequestEvent"),
    @JsonSubTypes.Type(value = GitHubPullRequestReviewCommentEvent.class, name = "PullRequestReviewCommentEvent"),
    @JsonSubTypes.Type(value = GitHubPullRequestReviewEvent.class, name = "PullRequestReviewEvent"),
    @JsonSubTypes.Type(value = GitHubCommitCommentEvent.class, name = "CommitCommentEvent"),
    @JsonSubTypes.Type(value = GitHubReleaseEvent.class, name = "ReleaseEvent"),
    @JsonSubTypes.Type(value = GitHubWatchEvent.class, name = "WatchEvent")
})
public sealed interface GitHubEventPayload
        permits GitHubCreateEvent,
                GitHubDeleteEvent,
                GitHubDiscussionEvent,
                GitHubIssuesEvent,
                GitHubIssueCommentEvent,
                GitHubForkEvent,
                GitHubGollumEvent,
                GitHubMemberEvent,
                GitHubPublicEvent,
                GitHubPushEvent,
                GitHubPullRequestEvent,
                GitHubPullRequestReviewCommentEvent,
                GitHubPullRequestReviewEvent,
                GitHubCommitCommentEvent,
                GitHubReleaseEvent,
                GitHubWatchEvent,
                GitHubEventPayloadUnknown {}
