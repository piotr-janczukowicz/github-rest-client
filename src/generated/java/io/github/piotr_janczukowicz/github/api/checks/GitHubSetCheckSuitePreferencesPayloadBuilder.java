package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCheckSuitePreferencesPayloadBuilder {

    private List<GitHubSetSuitesPreferencesAutoTriggerCheck> autoTriggerChecks;

    private GitHubSetCheckSuitePreferencesPayloadBuilder() {}

    public static GitHubSetCheckSuitePreferencesPayloadBuilder builder() {
        return new GitHubSetCheckSuitePreferencesPayloadBuilder();
    }

    public static GitHubSetCheckSuitePreferencesPayloadBuilder builder(final GitHubSetCheckSuitePreferencesPayload from) {
        return new GitHubSetCheckSuitePreferencesPayloadBuilder()
                .autoTriggerChecks(from.autoTriggerChecks());
    }

    public GitHubSetCheckSuitePreferencesPayloadBuilder autoTriggerChecks(final List<GitHubSetSuitesPreferencesAutoTriggerCheck> autoTriggerChecks) {
        this.autoTriggerChecks = autoTriggerChecks;
        return this;
    }

    public GitHubSetCheckSuitePreferencesPayload build() {
        return new GitHubSetCheckSuitePreferencesPayload(autoTriggerChecks);
    }
}
