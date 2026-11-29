package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubSimpleUser.class), @JsonSubTypes.Type(GitHubTeam.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubPendingDeploymentReviewerUnknown.class)
public sealed interface GitHubPendingDeploymentReviewer
        permits GitHubSimpleUser, GitHubTeam, GitHubPendingDeploymentReviewerUnknown {}
