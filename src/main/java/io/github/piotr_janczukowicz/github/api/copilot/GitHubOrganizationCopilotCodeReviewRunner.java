package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubOrganizationCopilotCodeReviewRunner(
        GitHubOrganizationCopilotCodeReviewRunnerRunnerType runnerType,
        List<String> runnerLabels,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String runnerGroupName,
        boolean allowRepositoryCustomization,
        GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy configuredBy) {
    public GitHubOrganizationCopilotCodeReviewRunner {
        requireNonNull(runnerType, "runnerType");
        requireNonNull(runnerLabels, "runnerLabels");
        requireNonNull(configuredBy, "configuredBy");
    }
}
