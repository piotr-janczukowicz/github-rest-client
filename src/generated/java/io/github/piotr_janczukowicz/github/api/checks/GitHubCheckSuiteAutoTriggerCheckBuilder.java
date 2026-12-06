package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckSuiteAutoTriggerCheckBuilder {

    private long appId;
    private boolean setting;

    private GitHubCheckSuiteAutoTriggerCheckBuilder() {}

    public static GitHubCheckSuiteAutoTriggerCheckBuilder builder() {
        return new GitHubCheckSuiteAutoTriggerCheckBuilder();
    }

    public static GitHubCheckSuiteAutoTriggerCheckBuilder builder(final GitHubCheckSuiteAutoTriggerCheck from) {
        return new GitHubCheckSuiteAutoTriggerCheckBuilder()
                .appId(from.appId())
                .setting(from.setting());
    }

    public GitHubCheckSuiteAutoTriggerCheckBuilder appId(final long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubCheckSuiteAutoTriggerCheckBuilder setting(final boolean setting) {
        this.setting = setting;
        return this;
    }

    public GitHubCheckSuiteAutoTriggerCheck build() {
        return new GitHubCheckSuiteAutoTriggerCheck(appId, setting);
    }
}
