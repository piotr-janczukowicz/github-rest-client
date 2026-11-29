package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubGetTaskByRepoAndIdResponseArtifactDataById.class),
    @JsonSubTypes.Type(GitHubGetTaskByRepoAndIdResponseArtifactDataByRef.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubGetTaskByRepoAndIdResponseArtifactDataUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubGetTaskByRepoAndIdResponseArtifactData
        permits GitHubGetTaskByRepoAndIdResponseArtifactDataById,
                GitHubGetTaskByRepoAndIdResponseArtifactDataByRef,
                GitHubGetTaskByRepoAndIdResponseArtifactDataUnknown {}
