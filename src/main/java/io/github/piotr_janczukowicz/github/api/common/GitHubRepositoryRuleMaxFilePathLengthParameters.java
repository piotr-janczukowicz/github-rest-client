package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRuleMaxFilePathLengthParameters(int maxFilePathLength) {
    public GitHubRepositoryRuleMaxFilePathLengthParameters {
        requireBetween(maxFilePathLength, 1, 32_767, "maxFilePathLength");
    }
}
