package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubAuthenticatedUser.class), @JsonSubTypes.Type(GitHubUser.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubUser.class)
public sealed interface GitHubUserView permits GitHubAuthenticatedUser, GitHubUser {}
