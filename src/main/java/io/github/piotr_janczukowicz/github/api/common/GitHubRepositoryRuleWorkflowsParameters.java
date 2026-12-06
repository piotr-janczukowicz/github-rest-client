package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRuleWorkflowsParameters(
        @Nullable Boolean doNotEnforceOnCreate, List<GitHubRepositoryRuleParamsWorkflowFileReference> workflows) {
    public GitHubRepositoryRuleWorkflowsParameters {
        workflows = ListUtils.copyOf(workflows, "workflows");
    }
}
