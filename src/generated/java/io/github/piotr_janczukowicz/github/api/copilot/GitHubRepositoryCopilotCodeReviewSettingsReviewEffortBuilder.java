package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder {

    private String configured;
    private String effective;

    private GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder() {}

    public static GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder builder() {
        return new GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder();
    }

    public static GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder builder(final GitHubRepositoryCopilotCodeReviewSettingsReviewEffort from) {
        return new GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder()
                .configured(from.configured())
                .effective(from.effective());
    }

    public GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder configured(final String configured) {
        this.configured = configured;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder effective(final String effective) {
        this.effective = effective;
        return this;
    }

    public GitHubRepositoryCopilotCodeReviewSettingsReviewEffort build() {
        return new GitHubRepositoryCopilotCodeReviewSettingsReviewEffort(configured, effective);
    }
}
