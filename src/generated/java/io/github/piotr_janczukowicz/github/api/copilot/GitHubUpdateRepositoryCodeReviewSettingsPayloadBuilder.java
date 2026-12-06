package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder {

    private String reviewEffort;
    private GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter severityFilter;
    private Boolean customInstructionsEnabled;
    private Boolean mcpEnabled;
    private Boolean crossRepoContextEnabled;

    private GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder() {}

    public static GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder builder() {
        return new GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder();
    }

    public static GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder builder(final GitHubUpdateRepositoryCodeReviewSettingsPayload from) {
        return new GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder()
                .reviewEffort(from.reviewEffort())
                .severityFilter(from.severityFilter())
                .customInstructionsEnabled(from.customInstructionsEnabled())
                .mcpEnabled(from.mcpEnabled())
                .crossRepoContextEnabled(from.crossRepoContextEnabled());
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder reviewEffort(final String reviewEffort) {
        this.reviewEffort = reviewEffort;
        return this;
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder severityFilter(final GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter severityFilter) {
        this.severityFilter = severityFilter;
        return this;
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder customInstructionsEnabled(final Boolean customInstructionsEnabled) {
        this.customInstructionsEnabled = customInstructionsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder mcpEnabled(final Boolean mcpEnabled) {
        this.mcpEnabled = mcpEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder crossRepoContextEnabled(final Boolean crossRepoContextEnabled) {
        this.crossRepoContextEnabled = crossRepoContextEnabled;
        return this;
    }

    public GitHubUpdateRepositoryCodeReviewSettingsPayload build() {
        return new GitHubUpdateRepositoryCodeReviewSettingsPayload(reviewEffort, severityFilter, customInstructionsEnabled, mcpEnabled, crossRepoContextEnabled);
    }
}
