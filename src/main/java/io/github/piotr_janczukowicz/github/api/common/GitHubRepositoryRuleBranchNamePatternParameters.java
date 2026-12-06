package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRuleBranchNamePatternParameters(
        @Nullable String name, @Nullable Boolean negate, GitHubRepositoryRulePatternOperator operator, String pattern) {
    public GitHubRepositoryRuleBranchNamePatternParameters {
        requireNonNull(operator, "operator");
        requireNonNull(pattern, "pattern");
    }
}
