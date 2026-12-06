package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder {

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType type;
    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems items;
    private Integer minItems;
    private Integer maxItems;
    private Boolean uniqueItems;

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray from) {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder()
                .type(from.type())
                .items(from.items())
                .minItems(from.minItems())
                .maxItems(from.maxItems())
                .uniqueItems(from.uniqueItems());
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder type(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType type) {
        this.type = type;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder items(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItems items) {
        this.items = items;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder minItems(final Integer minItems) {
        this.minItems = minItems;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder maxItems(final Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder uniqueItems(final Boolean uniqueItems) {
        this.uniqueItems = uniqueItems;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray build() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray(type, items, minItems, maxItems, uniqueItems);
    }
}
