package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetSuitesPreferencesAutoTriggerCheckBuilder {

    private long appId;
    private boolean setting;

    private GitHubSetSuitesPreferencesAutoTriggerCheckBuilder() {}

    public static GitHubSetSuitesPreferencesAutoTriggerCheckBuilder builder() {
        return new GitHubSetSuitesPreferencesAutoTriggerCheckBuilder();
    }

    public static GitHubSetSuitesPreferencesAutoTriggerCheckBuilder builder(final GitHubSetSuitesPreferencesAutoTriggerCheck from) {
        return new GitHubSetSuitesPreferencesAutoTriggerCheckBuilder()
                .appId(from.appId())
                .setting(from.setting());
    }

    public GitHubSetSuitesPreferencesAutoTriggerCheckBuilder appId(final long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubSetSuitesPreferencesAutoTriggerCheckBuilder setting(final boolean setting) {
        this.setting = setting;
        return this;
    }

    public GitHubSetSuitesPreferencesAutoTriggerCheck build() {
        return new GitHubSetSuitesPreferencesAutoTriggerCheck(appId, setting);
    }
}
