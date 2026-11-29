package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload(List<String> labels) {
    public GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload {
        labels = ListUtils.copyOf(requireSizeAtMost(labels, 100, "labels"), "labels");
    }
}
