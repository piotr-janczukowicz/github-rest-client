package io.github.piotr_janczukowicz.github.api.agenttasks;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubListTasksForRepoTaskArtifactDataById.class),
    @JsonSubTypes.Type(GitHubListTasksForRepoTaskArtifactDataByRef.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubListTasksForRepoTaskArtifactDataUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubListTasksForRepoTaskArtifactData
        permits GitHubListTasksForRepoTaskArtifactDataById,
                GitHubListTasksForRepoTaskArtifactDataByRef,
                GitHubListTasksForRepoTaskArtifactDataUnknown {}
