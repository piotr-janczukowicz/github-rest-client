package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDeploymentBranchPolicySettings(boolean protectedBranches, boolean customBranchPolicies) {}
