package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCheckSuitePreference(GitHubCheckSuitePreferences preferences, GitHubMinimalRepository repository) {
    public GitHubCheckSuitePreference {
        requireNonNull(preferences, "preferences");
        requireNonNull(repository, "repository");
    }
}
