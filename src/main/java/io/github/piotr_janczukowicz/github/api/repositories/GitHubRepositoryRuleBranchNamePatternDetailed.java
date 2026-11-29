package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleBranchNamePatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleBranchNamePatternType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubRepositoryRuleBranchNamePatternDetailed(
        GitHubRepositoryRuleBranchNamePatternType type,
        @Nullable GitHubRepositoryRuleBranchNamePatternParameters parameters,
        @Nullable GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType,
        @Nullable String rulesetSource,
        @Nullable Long rulesetId)
        implements GitHubRepositoryRuleDetailed {
    public GitHubRepositoryRuleBranchNamePatternDetailed {
        requireNonNull(type, "type");
    }
}
