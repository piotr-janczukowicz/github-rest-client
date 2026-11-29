package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubCreateForAuthenticatedUserRepositoryPayload.class),
    @JsonSubTypes.Type(GitHubCreateForAuthenticatedUserPullRequestPayload.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCreateForAuthenticatedUserPayload
        permits GitHubCreateForAuthenticatedUserRepositoryPayload, GitHubCreateForAuthenticatedUserPullRequestPayload {}
