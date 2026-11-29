package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload(List<String> labels) {
    public GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload {
        labels = ListUtils.copyOf(requireSizeBetween(labels, 1, 100, "labels"), "labels");
    }
}
