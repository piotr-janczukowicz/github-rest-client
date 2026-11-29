package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown(
        @JsonAnyGetter Map<String, Object> properties)
        implements GitHubListAvailableRepoAutomationTriggersItemFieldSchema {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.copyWithNullValues(properties);
    }
}
