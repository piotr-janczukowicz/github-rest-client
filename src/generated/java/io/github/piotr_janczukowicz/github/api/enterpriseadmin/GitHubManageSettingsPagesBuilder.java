package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsPagesBuilder {

    private Boolean enabled;

    private GitHubManageSettingsPagesBuilder() {}

    public static GitHubManageSettingsPagesBuilder builder() {
        return new GitHubManageSettingsPagesBuilder();
    }

    public static GitHubManageSettingsPagesBuilder builder(final GitHubManageSettingsPages from) {
        return new GitHubManageSettingsPagesBuilder()
                .enabled(from.enabled());
    }

    public GitHubManageSettingsPagesBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsPages build() {
        return new GitHubManageSettingsPages(enabled);
    }
}
