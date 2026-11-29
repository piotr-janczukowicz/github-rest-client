package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({@JsonSubTypes.Type(GitHubSimpleUser.class), @JsonSubTypes.Type(GitHubOrganizationSimple.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubCopilotSpaceOwnerUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCopilotSpaceOwner
        permits GitHubSimpleUser, GitHubOrganizationSimple, GitHubCopilotSpaceOwnerUnknown {}
