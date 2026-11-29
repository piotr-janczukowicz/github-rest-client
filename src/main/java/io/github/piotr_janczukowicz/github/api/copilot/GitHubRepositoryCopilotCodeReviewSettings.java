package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRepositoryCopilotCodeReviewSettings(
        GitHubRepositoryCopilotCodeReviewSettingsReviewEffort reviewEffort,
        List<String> availableReviewEfforts,
        GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter severityFilter,
        boolean customInstructionsEnabled,
        boolean mcpEnabled,
        boolean crossRepoContextEnabled) {
    public GitHubRepositoryCopilotCodeReviewSettings {
        requireNonNull(reviewEffort, "reviewEffort");
        requireNonNull(availableReviewEfforts, "availableReviewEfforts");
        requireNonNull(severityFilter, "severityFilter");
    }
}
