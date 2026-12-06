package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder {

    private GitHubAutomationTriggerFieldSchemaArrayItemsType type;
    private List<String> enumValues;
    private Integer minLength;

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder builder(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems from) {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder()
                .type(from.type())
                .enumValues(from.enumValues())
                .minLength(from.minLength());
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder type(final GitHubAutomationTriggerFieldSchemaArrayItemsType type) {
        this.type = type;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder enumValues(final List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder minLength(final Integer minLength) {
        this.minLength = minLength;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems build() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems(type, enumValues, minLength);
    }
}
