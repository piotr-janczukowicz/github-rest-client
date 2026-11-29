package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCustomDeploymentRuleIntegrationsPage(
        @Nullable Integer totalCount,

        @JsonProperty("available_custom_deployment_protection_rule_integrations") @Nullable List<GitHubCustomDeploymentRuleApp> availableCustomDeploymentRuleIntegrations) {}
