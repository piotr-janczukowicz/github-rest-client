package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubArtifactWorkflowRun(
        @Nullable Long id,
        @Nullable Long repositoryId,
        @Nullable Long headRepositoryId,
        @Nullable String headBranch,
        @Nullable String headSha) {}
