package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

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
public record GitHubAutomationWorkflowRunTriggerPayload(
        List<String> workflows,
        List<GitHubAutomationWorkflowRunConclusionInput> conclusions,
        @Nullable String query,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    public GitHubAutomationWorkflowRunTriggerPayload {
        workflows = ListUtils.copyOf(requireNonEmpty(workflows, "workflows"), "workflows");
        for (final String item : workflows) {
            requireNonNull(item, "workflows item");
            requireMinLength(item, 1, "workflows item");
        }
        conclusions = ListUtils.copyOf(requireSizeBetween(conclusions, 1, 1, "conclusions"), "conclusions");
        requireMinLength(query, 1, "query");
    }
}
