package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubRepositoryRuleFileExtensionRestriction(
        GitHubRepositoryRuleFileExtensionRestrictionType type,
        @Nullable GitHubRepositoryRuleFileExtensionRestrictionParameters parameters)
        implements GitHubOrgRule, GitHubRepositoryRule {
    public GitHubRepositoryRuleFileExtensionRestriction {
        requireNonNull(type, "type");
    }
}
