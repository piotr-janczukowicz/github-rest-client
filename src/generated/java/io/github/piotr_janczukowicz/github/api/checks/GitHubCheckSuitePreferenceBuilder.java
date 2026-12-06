package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;

@Generated
public final class GitHubCheckSuitePreferenceBuilder {

    private GitHubCheckSuitePreferences preferences;
    private GitHubMinimalRepository repository;

    private GitHubCheckSuitePreferenceBuilder() {}

    public static GitHubCheckSuitePreferenceBuilder builder() {
        return new GitHubCheckSuitePreferenceBuilder();
    }

    public static GitHubCheckSuitePreferenceBuilder builder(final GitHubCheckSuitePreference from) {
        return new GitHubCheckSuitePreferenceBuilder()
                .preferences(from.preferences())
                .repository(from.repository());
    }

    public GitHubCheckSuitePreferenceBuilder preferences(final GitHubCheckSuitePreferences preferences) {
        this.preferences = preferences;
        return this;
    }

    public GitHubCheckSuitePreferenceBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCheckSuitePreference build() {
        return new GitHubCheckSuitePreference(preferences, repository);
    }
}
