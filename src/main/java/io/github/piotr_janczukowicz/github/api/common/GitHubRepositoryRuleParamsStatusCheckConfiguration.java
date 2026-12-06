package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRuleParamsStatusCheckConfiguration(
        String context, @Nullable Long integrationId) {
    public GitHubRepositoryRuleParamsStatusCheckConfiguration {
        requireNonNull(context, "context");
    }
}
