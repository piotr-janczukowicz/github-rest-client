package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer(
        long id, GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewerType type) {
    public GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer {
        requireNonNull(type, "type");
    }
}
