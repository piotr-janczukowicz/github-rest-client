package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSetRepositoryAccessDefaultLevelPayload(GitHubDependabotRepositoryAccessDefaultLevel defaultLevel) {
    public GitHubSetRepositoryAccessDefaultLevelPayload {
        requireNonNull(defaultLevel, "defaultLevel");
    }
}
