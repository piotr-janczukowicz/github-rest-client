package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder {

    private String defaultReviewEffort;

    private GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder() {}

    public static GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder builder() {
        return new GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder();
    }

    public static GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder builder(final GitHubUpdateOrganizationCodeReviewSettingsPayload from) {
        return new GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder()
                .defaultReviewEffort(from.defaultReviewEffort());
    }

    public GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder defaultReviewEffort(final String defaultReviewEffort) {
        this.defaultReviewEffort = defaultReviewEffort;
        return this;
    }

    public GitHubUpdateOrganizationCodeReviewSettingsPayload build() {
        return new GitHubUpdateOrganizationCodeReviewSettingsPayload(defaultReviewEffort);
    }
}
