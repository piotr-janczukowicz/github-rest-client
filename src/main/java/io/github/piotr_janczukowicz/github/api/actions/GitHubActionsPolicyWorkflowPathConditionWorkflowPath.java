package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubActionsPolicyWorkflowPathConditionWorkflowPath(List<String> include, List<String> exclude) {
    public GitHubActionsPolicyWorkflowPathConditionWorkflowPath {
        include = ListUtils.copyOf(include, "include");
        exclude = ListUtils.copyOf(exclude, "exclude");
    }
}
