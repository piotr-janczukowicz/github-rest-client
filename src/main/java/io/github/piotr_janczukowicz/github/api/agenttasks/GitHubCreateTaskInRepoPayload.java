package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateTaskInRepoPayload(
        String prompt,
        @Nullable String model,
        @Nullable String customAgent,
        @Nullable Boolean createPullRequest,
        @Nullable String baseRef,
        @Nullable String headRef) {
    public GitHubCreateTaskInRepoPayload {
        requireNonNull(prompt, "prompt");
    }
}
