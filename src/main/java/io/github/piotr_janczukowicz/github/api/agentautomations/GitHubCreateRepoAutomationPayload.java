package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateRepoAutomationPayload(
        String name,
        @Nullable GitHubAutomationTriggerPayload triggers,
        String prompt,
        @Nullable String model,
        @Nullable GitHubAutomationReasoningEffort reasoningEffort,
        @Nullable List<String> tools,
        @Nullable Boolean enabled,
        @Nullable GitHubCreateRepoAutomationType type,
        @Nullable Boolean requireActorWritePermission,
        @Nullable Boolean continuousHistory) {
    public GitHubCreateRepoAutomationPayload {
        requireNonNull(name, "name");
        requireNonNull(prompt, "prompt");
        requireMaxLength(prompt, 10_000, "prompt");
        tools = ListUtils.copy(tools);
    }
}
