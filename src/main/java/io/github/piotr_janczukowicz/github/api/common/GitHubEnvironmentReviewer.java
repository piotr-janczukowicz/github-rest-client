package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubSimpleUser.class), @JsonSubTypes.Type(GitHubTeam.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubEnvironmentReviewerUnknown.class)
public sealed interface GitHubEnvironmentReviewer
        permits GitHubSimpleUser, GitHubTeam, GitHubEnvironmentReviewerUnknown {}
