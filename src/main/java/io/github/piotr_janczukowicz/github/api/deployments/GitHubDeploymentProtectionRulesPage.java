package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDeploymentProtectionRulesPage(
        @Nullable Integer totalCount, @Nullable List<GitHubDeploymentProtectionRule> customDeploymentProtectionRules) {}
