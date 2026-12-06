package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubRepositoryRuleCreation(GitHubRepositoryRuleCreationType type)
        implements GitHubOrgRule, GitHubRepositoryRule {
    public GitHubRepositoryRuleCreation {
        requireNonNull(type, "type");
    }
}
