package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray(
        GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType type,
        GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems items,
        @JsonProperty("minItems") @Nullable Integer minItems,
        @JsonProperty("maxItems") @Nullable Integer maxItems,
        @JsonProperty("uniqueItems") @Nullable Boolean uniqueItems)
        implements GitHubListAvailableRepoAutomationTriggersItemFieldSchema {
    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray {
        requireNonNull(type, "type");
        requireNonNull(items, "items");
        requireAtLeast(minItems, 0, "minItems");
        requireAtLeast(maxItems, 0, "maxItems");
    }
}
