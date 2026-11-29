package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubGetTaskByIdResponseArtifactDataById.class),
    @JsonSubTypes.Type(GitHubGetTaskByIdResponseArtifactDataByRef.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubGetTaskByIdResponseArtifactDataUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubGetTaskByIdResponseArtifactData
        permits GitHubGetTaskByIdResponseArtifactDataById,
                GitHubGetTaskByIdResponseArtifactDataByRef,
                GitHubGetTaskByIdResponseArtifactDataUnknown {}
