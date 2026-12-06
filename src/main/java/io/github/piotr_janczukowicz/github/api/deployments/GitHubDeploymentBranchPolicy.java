package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDeploymentBranchPolicy(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String name,
        @Nullable GitHubDeploymentBranchPolicyType type) {}
