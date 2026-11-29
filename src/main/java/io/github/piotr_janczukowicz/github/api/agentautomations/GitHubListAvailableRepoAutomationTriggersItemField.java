package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAvailableRepoAutomationTriggersItemField(
        String id,
        String label,
        boolean required,
        @Nullable String description,
        GitHubListAvailableRepoAutomationTriggersItemFieldSchema schema) {
    public GitHubListAvailableRepoAutomationTriggersItemField {
        requireNonNull(id, "id");
        requireNonNull(label, "label");
        requireNonNull(schema, "schema");
    }
}
