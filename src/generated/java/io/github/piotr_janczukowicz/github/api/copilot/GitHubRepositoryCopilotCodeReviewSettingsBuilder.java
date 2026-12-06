package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryCopilotCodeReviewSettingsBuilder {

    private GitHubRepositoryCopilotCodeReviewSettingsReviewEffort reviewEffort;
    private List<String> availableReviewEfforts;
    private GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter severityFilter;
    private boolean customInstructionsEnabled;
    private boolean mcpEnabled;
    private boolean crossRepoContextEnabled;

    private GitHubRepositoryCopilotCodeReviewSettingsBuilder() {}

    public static GitHubRepositoryCopilotCodeReviewSettingsBuilder builder() {
        return new GitHubRepositoryCopilotCodeReviewSettingsBuilder();
    }

    public static GitHubRepositoryCopilotCodeReviewSettingsBuilder builder(final GitHubRepositoryCopilotCodeReviewSettings from) {
        return new GitHubRepositoryCopilotCodeReviewSettingsBuilder()
                .reviewEffort(from.reviewEffort())
                .availableReviewEfforts(from.availableReviewEfforts())
                .severityFilter(from.severityFilter())
                .customInstructionsEnabled(from.customInstructionsEnabled())
                .mcpEnabled(from.mcpEnabled())
                .crossRepoContextEnabled(from.crossRepoContextEnabled());
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder reviewEffort(final GitHubRepositoryCopilotCodeReviewSettingsReviewEffort reviewEffort) {
        this.reviewEffort = reviewEffort;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder availableReviewEfforts(final List<String> availableReviewEfforts) {
        this.availableReviewEfforts = availableReviewEfforts;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder severityFilter(final GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter severityFilter) {
        this.severityFilter = severityFilter;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder customInstructionsEnabled(final boolean customInstructionsEnabled) {
        this.customInstructionsEnabled = customInstructionsEnabled;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder mcpEnabled(final boolean mcpEnabled) {
        this.mcpEnabled = mcpEnabled;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsBuilder crossRepoContextEnabled(final boolean crossRepoContextEnabled) {
        this.crossRepoContextEnabled = crossRepoContextEnabled;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettings build() {
        return new GitHubRepositoryCopilotCodeReviewSettings(reviewEffort, availableReviewEfforts, severityFilter, customInstructionsEnabled, mcpEnabled, crossRepoContextEnabled);
    }
}
