package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRuleSuiteEvaluation(
        @Nullable GitHubRuleSuiteRuleSource ruleSource,
        @Nullable GitHubRuleSuiteRuleEvaluationEnforcement enforcement,
        @Nullable GitHubRuleSuiteRuleEvaluationResult result,
        @Nullable String ruleType,

        @JsonTypeInfo(
                use = JsonTypeInfo.Id.NAME,
                include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
                property = "rule_type",
                defaultImpl = GitHubRuleSuiteMetadataUnknown.class)
        @Nullable GitHubRuleSuiteMetadata metadata,

        @Nullable String details) {}
