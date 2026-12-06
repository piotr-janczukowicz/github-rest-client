package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSelfHostedRunnersSettings(
        GitHubSelfHostedRunnersEnabledRepositories enabledRepositories,
        @Nullable String selectedRepositoriesUrl) {
    public GitHubSelfHostedRunnersSettings {
        requireNonNull(enabledRepositories, "enabledRepositories");
    }
}
