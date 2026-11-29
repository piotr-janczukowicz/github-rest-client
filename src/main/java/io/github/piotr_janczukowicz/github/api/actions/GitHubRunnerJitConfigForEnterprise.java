package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubRunnerJitConfigForEnterprise(GitHubRunner runner, String encodedJitConfig) {
    public GitHubRunnerJitConfigForEnterprise {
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
        return "GitHubRunnerJitConfigForEnterprise[runner=" + runner + ", encodedJitConfig=<redacted>]";
    }
}
