package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubAutomationPullRequestCommentTrigger(
        List<GitHubAutomationPullRequestCommentCommentType> commentTypes,
        @Nullable String query,
        @Nullable List<String> paths,
        @Nullable String bodySubstring,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    public GitHubAutomationPullRequestCommentTrigger {
        requireNonNull(commentTypes, "commentTypes");
        requireSizeBetween(commentTypes, 1, 2, "commentTypes");
        requireMinLength(query, 1, "query");
        if (paths != null) {
            requireNonEmpty(paths, "paths");
            for (final String item : paths) {
                requireNonNull(item, "paths item");
                requireMinLength(item, 1, "paths item");
            }
        }
    }
}
