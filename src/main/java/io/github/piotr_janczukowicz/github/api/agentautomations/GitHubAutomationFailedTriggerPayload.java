package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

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
public record GitHubAutomationFailedTriggerPayload(
        List<String> automationIds,
        @Nullable List<GitHubAutomationFailedReasonInput> reasons,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    private static final String PARAM_AUTOMATION_IDS = "automationIds";

    public GitHubAutomationFailedTriggerPayload {
        automationIds = ListUtils.copyOf(
                requireUniqueItems(requireSizeBetween(automationIds, 1, 3, PARAM_AUTOMATION_IDS), PARAM_AUTOMATION_IDS),
                PARAM_AUTOMATION_IDS);
        reasons = ListUtils.copy(requireUniqueItems(requireSizeBetween(reasons, 1, 3, "reasons"), "reasons"));
    }
}
