package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName(
        @Nullable List<String> include,
        @Nullable List<String> exclude,
        @JsonProperty("protected") @Nullable Boolean isProtected) {
    public GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName {
        include = ListUtils.copy(include);
        exclude = ListUtils.copy(exclude);
    }
}
