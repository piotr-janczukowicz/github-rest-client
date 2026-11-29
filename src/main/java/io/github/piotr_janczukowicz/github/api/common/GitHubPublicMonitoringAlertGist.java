package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubBaseGist.class),
    @JsonSubTypes.Type(GitHubPublicMonitoringAlertGistReference.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubPublicMonitoringAlertGistReference.class)
@Flavors(GitHubFlavor.GHEC)
public sealed interface GitHubPublicMonitoringAlertGist
        permits GitHubBaseGist, GitHubPublicMonitoringAlertGistReference {}
