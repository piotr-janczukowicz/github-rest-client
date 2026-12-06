package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateDeploymentBranchPolicyPayload(String name) {
    public GitHubUpdateDeploymentBranchPolicyPayload {
        requireNonNull(name, "name");
    }
}
