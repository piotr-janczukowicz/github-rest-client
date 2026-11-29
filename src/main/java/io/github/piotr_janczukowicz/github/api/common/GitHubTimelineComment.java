package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubPullRequestReviewComment.class), @JsonSubTypes.Type(GitHubCommitComment.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubCommitComment.class)
public sealed interface GitHubTimelineComment permits GitHubPullRequestReviewComment, GitHubCommitComment {}
