package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubIssue.class, name = "Issue"),
    @JsonSubTypes.Type(value = GitHubPullRequestSimple.class, name = "PullRequest"),
    @JsonSubTypes.Type(value = GitHubProjectDraftIssue.class, name = "DraftIssue")
})
public sealed interface GitHubProjectItemContent
        permits GitHubIssue, GitHubPullRequestSimple, GitHubProjectDraftIssue, GitHubProjectItemContentUnknown {}
