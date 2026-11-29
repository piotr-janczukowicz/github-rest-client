package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubRepositoryRuleRequiredLinearHistory(GitHubRepositoryRuleRequiredLinearHistoryType type)
        implements GitHubOrgRule, GitHubRepositoryRule {
    public GitHubRepositoryRuleRequiredLinearHistory {
        requireNonNull(type, "type");
    }
}
