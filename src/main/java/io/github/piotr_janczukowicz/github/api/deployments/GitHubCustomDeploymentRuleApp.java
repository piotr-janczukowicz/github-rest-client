package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCustomDeploymentRuleApp(long id, String slug, String integrationUrl, String nodeId) {
    public GitHubCustomDeploymentRuleApp {
        requireNonNull(slug, "slug");
        requireNonNull(integrationUrl, "integrationUrl");
        requireNonNull(nodeId, "nodeId");
    }
}
