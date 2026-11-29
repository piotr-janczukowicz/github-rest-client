package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleParamsRequiredReviewerConfiguration(
        List<String> filePatterns,
        int minimumApprovals,
        GitHubRepositoryRuleParamsRequiredReviewerConfigurationReviewer reviewer) {
    public GitHubRepositoryRuleParamsRequiredReviewerConfiguration {
        filePatterns = ListUtils.copyOf(filePatterns, "filePatterns");
        requireNonNull(reviewer, "reviewer");
    }
}
