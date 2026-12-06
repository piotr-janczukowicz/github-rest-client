package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder {

    private String configured;
    private String effective;
    private String githubDefault;
    private boolean editable;
    private GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy managedBy;

    private GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder() {}

    public static GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder builder() {
        return new GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder();
    }

    public static GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder builder(final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort from) {
        return new GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder()
                .configured(from.configured())
                .effective(from.effective())
                .githubDefault(from.githubDefault())
                .editable(from.editable())
                .managedBy(from.managedBy());
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder configured(final String configured) {
        this.configured = configured;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder effective(final String effective) {
        this.effective = effective;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder githubDefault(final String githubDefault) {
        this.githubDefault = githubDefault;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder managedBy(final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy managedBy) {
        this.managedBy = managedBy;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort build() {
        return new GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort(configured, effective, githubDefault, editable, managedBy);
    }
}
