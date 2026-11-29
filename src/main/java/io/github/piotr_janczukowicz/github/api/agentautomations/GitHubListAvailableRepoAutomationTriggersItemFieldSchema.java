package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString.class, name = "string"),
    @JsonSubTypes.Type(value = GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray.class, name = "array"),
    @JsonSubTypes.Type(value = GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger.class, name = "integer")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubListAvailableRepoAutomationTriggersItemFieldSchema
        permits GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown {}
