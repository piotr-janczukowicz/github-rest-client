package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubIssueArtifact.class),
    @JsonSubTypes.Type(GitHubGetIssueArtifactResponseWithVersions.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubGetIssueArtifactResponseUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubGetIssueArtifactResponse
        permits GitHubIssueArtifact,
                GitHubGetIssueArtifactResponseWithVersions,
                GitHubGetIssueArtifactResponseUnknown {}
