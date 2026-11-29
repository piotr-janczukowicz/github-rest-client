package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({@JsonSubTypes.Type(GitHubSimpleUser.class), @JsonSubTypes.Type(GitHubPublicMonitoringSecretAuthor.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubPublicMonitoringSecretAuthor.class)
@Flavors(GitHubFlavor.GHEC)
public sealed interface GitHubPublicMonitoringAlertSecretAuthor
        permits GitHubSimpleUser, GitHubPublicMonitoringSecretAuthor {}
