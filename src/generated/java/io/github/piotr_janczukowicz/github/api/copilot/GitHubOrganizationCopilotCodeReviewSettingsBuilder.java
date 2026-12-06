package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationCopilotCodeReviewSettingsBuilder {

    private GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort defaultReviewEffort;
    private List<String> availableReviewEfforts;

    private GitHubOrganizationCopilotCodeReviewSettingsBuilder() {}

    public static GitHubOrganizationCopilotCodeReviewSettingsBuilder builder() {
        return new GitHubOrganizationCopilotCodeReviewSettingsBuilder();
    }

    public static GitHubOrganizationCopilotCodeReviewSettingsBuilder builder(final GitHubOrganizationCopilotCodeReviewSettings from) {
        return new GitHubOrganizationCopilotCodeReviewSettingsBuilder()
                .defaultReviewEffort(from.defaultReviewEffort())
                .availableReviewEfforts(from.availableReviewEfforts());
    }

    public GitHubOrganizationCopilotCodeReviewSettingsBuilder defaultReviewEffort(final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort defaultReviewEffort) {
        this.defaultReviewEffort = defaultReviewEffort;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsBuilder availableReviewEfforts(final List<String> availableReviewEfforts) {
        this.availableReviewEfforts = availableReviewEfforts;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettings build() {
        return new GitHubOrganizationCopilotCodeReviewSettings(defaultReviewEffort, availableReviewEfforts);
    }
}
