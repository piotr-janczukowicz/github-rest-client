package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRulesetLinks(
        @Nullable GitHubRepositoryRulesetLink self,
        @Nullable GitHubRepositoryRulesetLink html) {}
