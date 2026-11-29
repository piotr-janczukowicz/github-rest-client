package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetAutomationRevisionResponse(
        String id,
        String automationId,
        long revisionNumber,
        GitHubAutomationRevisionChangeType changeType,
        @Nullable GitHubGetAutomationRevisionResponseCreator creator,
        @Nullable GitHubGetAutomationRevisionResponseEditor editor,
        @Nullable GitHubAutomationRevisionEditorType editorType,
        Instant changedAt,
        @Nullable String restoredFromRevisionId,
        @Nullable GitHubGetAutomationRevisionResponseSnapshot snapshot) {
    public GitHubGetAutomationRevisionResponse {
        requireNonNull(id, "id");
        requireNonNull(automationId, "automationId");
        requireNonNull(changeType, "changeType");
        requireNonNull(changedAt, "changedAt");
    }
}
