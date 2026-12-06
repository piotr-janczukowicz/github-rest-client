package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRulesetConditionsRepositoryIdTarget(
        GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
    public GitHubRepositoryRulesetConditionsRepositoryIdTarget {
        requireNonNull(repositoryId, "repositoryId");
    }
}
