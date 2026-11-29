package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubSetRepositoryRunnerSettingsPayload(
        GitHubSetRepositoryRunnerSettingsRunnerType runnerType,
        @Nullable List<String> runnerLabels,
        @Nullable OptionalNull<String> runnerGroup) {
    public GitHubSetRepositoryRunnerSettingsPayload {
        requireNonNull(runnerType, "runnerType");
        runnerLabels = ListUtils.copy(requireSizeBetween(runnerLabels, 1, 1, "runnerLabels"));
    }
}
