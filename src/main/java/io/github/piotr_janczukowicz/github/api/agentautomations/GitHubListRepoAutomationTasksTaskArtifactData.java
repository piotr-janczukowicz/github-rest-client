package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubListRepoAutomationTasksTaskArtifactDataById.class),
    @JsonSubTypes.Type(GitHubListRepoAutomationTasksTaskArtifactDataByRef.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubListRepoAutomationTasksTaskArtifactDataUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubListRepoAutomationTasksTaskArtifactData
        permits GitHubListRepoAutomationTasksTaskArtifactDataById,
                GitHubListRepoAutomationTasksTaskArtifactDataByRef,
                GitHubListRepoAutomationTasksTaskArtifactDataUnknown {}
