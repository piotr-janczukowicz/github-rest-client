package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchProtectionSettingBuilder {

    private Boolean enabled;

    private GitHubBranchProtectionSettingBuilder() {}

    public static GitHubBranchProtectionSettingBuilder builder() {
        return new GitHubBranchProtectionSettingBuilder();
    }

    public static GitHubBranchProtectionSettingBuilder builder(final GitHubBranchProtectionSetting from) {
        return new GitHubBranchProtectionSettingBuilder()
                .enabled(from.enabled());
    }

    public GitHubBranchProtectionSettingBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubBranchProtectionSetting build() {
        return new GitHubBranchProtectionSetting(enabled);
    }
}
