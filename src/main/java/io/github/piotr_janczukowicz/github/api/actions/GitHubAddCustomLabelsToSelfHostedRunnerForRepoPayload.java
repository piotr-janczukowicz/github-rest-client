package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload(List<String> labels) {
    public GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload {
        labels = ListUtils.copyOf(requireSizeBetween(labels, 1, 100, "labels"), "labels");
    }
}
