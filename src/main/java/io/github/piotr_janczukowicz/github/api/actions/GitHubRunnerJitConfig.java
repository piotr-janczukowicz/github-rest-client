package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRunnerJitConfig(GitHubRunner runner, String encodedJitConfig) {
    public GitHubRunnerJitConfig {
        requireNonNull(runner, "runner");
        requireNonNull(encodedJitConfig, "encodedJitConfig");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encodedJitConfig} redacted
     */
    @Override
    public String toString() {
        return "GitHubRunnerJitConfig[runner=" + runner + ", encodedJitConfig=<redacted>]";
    }
}
