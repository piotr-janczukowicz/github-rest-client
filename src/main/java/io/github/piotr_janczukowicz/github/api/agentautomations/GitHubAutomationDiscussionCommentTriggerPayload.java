package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectEmpty;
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
public record GitHubAutomationDiscussionCommentTriggerPayload(
        @Nullable List<GitHubAutomationDiscussionCommentCommentTypeInput> commentTypes,
        @Nullable List<String> categories,
        @Nullable String bodySubstring,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    public GitHubAutomationDiscussionCommentTriggerPayload {
        commentTypes = ListUtils.copy(
                requireUniqueItems(requireSizeBetween(commentTypes, 1, 2, "commentTypes"), "commentTypes"));
        categories = ListUtils.copy(requireUniqueItems(rejectEmpty(categories, "categories"), "categories"));
    }
}
