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
public record GitHubAutomationPullRequestCommentTriggerPayload(
        List<GitHubAutomationPullRequestCommentCommentTypeInput> commentTypes,
        @Nullable String query,
        @Nullable List<String> paths,
        @Nullable String bodySubstring,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    private static final String PARAM_COMMENT_TYPES = "commentTypes";

    public GitHubAutomationPullRequestCommentTriggerPayload {
        commentTypes = ListUtils.copyOf(
                requireUniqueItems(requireSizeBetween(commentTypes, 1, 2, PARAM_COMMENT_TYPES), PARAM_COMMENT_TYPES),
                PARAM_COMMENT_TYPES);
        requireMinLength(query, 1, "query");
        if (paths != null) {
            paths = ListUtils.copyOf(requireNonEmpty(paths, "paths"), "paths");
            for (final String item : paths) {
                requireNonNull(item, "paths item");
                requireMinLength(item, 1, "paths item");
            }
        }
    }
}
