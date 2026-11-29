package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({@JsonSubTypes.Type(GitHubSimpleUser.class), @JsonSubTypes.Type(GitHubEnterprise.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubIntegrationOwnerUnknown.class)
public sealed interface GitHubIntegrationOwner
        permits GitHubSimpleUser, GitHubEnterprise, GitHubIntegrationOwnerUnknown {}
