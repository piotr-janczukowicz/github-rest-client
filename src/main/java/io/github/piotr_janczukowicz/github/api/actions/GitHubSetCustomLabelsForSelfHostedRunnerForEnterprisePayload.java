package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload(List<String> labels) {
    public GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload {
        labels = ListUtils.copyOf(requireSizeAtMost(labels, 100, "labels"), "labels");
    }
}
