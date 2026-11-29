package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSelfHostedRunnersSettings(
        GitHubSelfHostedRunnersEnabledRepositories enabledRepositories,
        @Nullable String selectedRepositoriesUrl) {
    public GitHubSelfHostedRunnersSettings {
        requireNonNull(enabledRepositories, "enabledRepositories");
    }
}
