package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsAvatarBuilder {

    private Boolean enabled;
    private String uri;

    private GitHubManageSettingsAvatarBuilder() {}

    public static GitHubManageSettingsAvatarBuilder builder() {
        return new GitHubManageSettingsAvatarBuilder();
    }

    public static GitHubManageSettingsAvatarBuilder builder(final GitHubManageSettingsAvatar from) {
        return new GitHubManageSettingsAvatarBuilder()
                .enabled(from.enabled())
                .uri(from.uri());
    }

    public GitHubManageSettingsAvatarBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsAvatarBuilder uri(final String uri) {
        this.uri = uri;
        return this;
    }

    public GitHubManageSettingsAvatar build() {
        return new GitHubManageSettingsAvatar(enabled, uri);
    }
}
