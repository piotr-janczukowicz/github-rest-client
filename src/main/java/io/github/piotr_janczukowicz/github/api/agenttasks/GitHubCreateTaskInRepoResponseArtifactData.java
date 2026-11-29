package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubCreateTaskInRepoResponseArtifactDataById.class),
    @JsonSubTypes.Type(GitHubCreateTaskInRepoResponseArtifactDataByRef.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubCreateTaskInRepoResponseArtifactDataUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCreateTaskInRepoResponseArtifactData
        permits GitHubCreateTaskInRepoResponseArtifactDataById,
                GitHubCreateTaskInRepoResponseArtifactDataByRef,
                GitHubCreateTaskInRepoResponseArtifactDataUnknown {}
