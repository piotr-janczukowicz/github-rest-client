package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeploymentProtectionRule(
        long id, String nodeId, boolean enabled, GitHubCustomDeploymentRuleApp app) {
    public GitHubDeploymentProtectionRule {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(app, "app");
    }
}
