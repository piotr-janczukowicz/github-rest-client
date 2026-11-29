package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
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
public record GitHubAutomationPullRequestReviewSubmittedTriggerPayload(
        @Nullable String query,
        @Nullable List<String> paths,
        List<GitHubAutomationPullRequestReviewSubmittedStateInput> states,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    private static final String PARAM_STATES = "states";

    public GitHubAutomationPullRequestReviewSubmittedTriggerPayload {
        requireMinLength(query, 1, "query");
        if (paths != null) {
            paths = ListUtils.copyOf(requireNonEmpty(paths, "paths"), "paths");
            for (final String item : paths) {
                requireNonNull(item, "paths item");
                requireMinLength(item, 1, "paths item");
            }
        }
        states = ListUtils.copyOf(
                requireUniqueItems(requireSizeBetween(states, 1, 3, PARAM_STATES), PARAM_STATES), PARAM_STATES);
    }
}
