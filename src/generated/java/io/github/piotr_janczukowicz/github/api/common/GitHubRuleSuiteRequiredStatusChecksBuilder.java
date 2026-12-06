package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRuleSuiteRequiredStatusChecksBuilder {

    private List<GitHubRuleSuiteCheck> checks;

    private GitHubRuleSuiteRequiredStatusChecksBuilder() {}

    public static GitHubRuleSuiteRequiredStatusChecksBuilder builder() {
        return new GitHubRuleSuiteRequiredStatusChecksBuilder();
    }

    public static GitHubRuleSuiteRequiredStatusChecksBuilder builder(final GitHubRuleSuiteRequiredStatusChecks from) {
        return new GitHubRuleSuiteRequiredStatusChecksBuilder()
                .checks(from.checks());
    }

    public GitHubRuleSuiteRequiredStatusChecksBuilder checks(final List<GitHubRuleSuiteCheck> checks) {
        this.checks = checks;
        return this;
    }

    public GitHubRuleSuiteRequiredStatusChecks build() {
        return new GitHubRuleSuiteRequiredStatusChecks(checks);
    }
}
