package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString(
        GitHubAutomationTriggerFieldSchemaArrayItemsType type,
        @JsonProperty("enum") @Nullable List<String> enumValues,
        @JsonProperty("minLength") @Nullable Integer minLength)
        implements GitHubListAvailableRepoAutomationTriggersItemFieldSchema {
    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString {
        requireNonNull(type, "type");
        requireAtLeast(minLength, 0, "minLength");
    }
}
