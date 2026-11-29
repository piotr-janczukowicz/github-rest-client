package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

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
public record GitHubEditRepoAutomationPayload(
        @Nullable String name,
        @Nullable Boolean enabled,
        @Nullable Boolean requireActorWritePermission,
        @Nullable Boolean continuousHistory,
        @Nullable String model,
        @Nullable GitHubAutomationReasoningEffort reasoningEffort,
        @Nullable GitHubAutomationTriggerPayload triggers,
        @Nullable String prompt,
        @Nullable List<String> tools) {
    public GitHubEditRepoAutomationPayload {
        requireMaxLength(prompt, 10_000, "prompt");
        tools = ListUtils.copy(tools);
    }
}
