package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubGenerateRunnerJitconfigForEnterprisePayload(
        String name,
        long runnerGroupId,
        List<String> labels,
        @Nullable String workFolder) {
    public GitHubGenerateRunnerJitconfigForEnterprisePayload {
        requireNonNull(name, "name");
        labels = ListUtils.copyOf(requireSizeBetween(labels, 1, 100, "labels"), "labels");
    }
}
