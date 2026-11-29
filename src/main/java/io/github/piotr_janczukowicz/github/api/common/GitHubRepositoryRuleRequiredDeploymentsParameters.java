package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleRequiredDeploymentsParameters(List<String> requiredDeploymentEnvironments) {
    public GitHubRepositoryRuleRequiredDeploymentsParameters {
        requiredDeploymentEnvironments =
                ListUtils.copyOf(requiredDeploymentEnvironments, "requiredDeploymentEnvironments");
    }
}
