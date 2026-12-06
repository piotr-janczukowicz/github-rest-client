package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProtectedBranchSettingBuilder {

    private boolean enabled;

    private GitHubProtectedBranchSettingBuilder() {}

    public static GitHubProtectedBranchSettingBuilder builder() {
        return new GitHubProtectedBranchSettingBuilder();
    }

    public static GitHubProtectedBranchSettingBuilder builder(final GitHubProtectedBranchSetting from) {
        return new GitHubProtectedBranchSettingBuilder()
                .enabled(from.enabled());
    }

    public GitHubProtectedBranchSettingBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubProtectedBranchSetting build() {
        return new GitHubProtectedBranchSetting(enabled);
    }
}
