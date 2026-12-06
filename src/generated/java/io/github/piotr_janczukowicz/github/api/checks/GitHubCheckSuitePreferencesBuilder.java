package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckSuitePreferencesBuilder {

    private List<GitHubCheckSuiteAutoTriggerCheck> autoTriggerChecks;

    private GitHubCheckSuitePreferencesBuilder() {}

    public static GitHubCheckSuitePreferencesBuilder builder() {
        return new GitHubCheckSuitePreferencesBuilder();
    }

    public static GitHubCheckSuitePreferencesBuilder builder(final GitHubCheckSuitePreferences from) {
        return new GitHubCheckSuitePreferencesBuilder()
                .autoTriggerChecks(from.autoTriggerChecks());
    }

    public GitHubCheckSuitePreferencesBuilder autoTriggerChecks(final List<GitHubCheckSuiteAutoTriggerCheck> autoTriggerChecks) {
        this.autoTriggerChecks = autoTriggerChecks;
        return this;
    }

    public GitHubCheckSuitePreferences build() {
        return new GitHubCheckSuitePreferences(autoTriggerChecks);
    }
}
