package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgRulesetConditions(
        @Nullable GitHubRepositoryRulesetConditionsRefName refName,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
    public GitHubOrgRulesetConditions {
        if ((repositoryName == null && repositoryId == null && repositoryProperty == null)
                || (repositoryName != null && repositoryId != null)
                || (repositoryName != null && repositoryProperty != null)
                || (repositoryId != null && repositoryProperty != null)) {
            throw new IllegalArgumentException(
                    "exactly one of repositoryName, repositoryId or repositoryProperty is required");
        }
    }
}
