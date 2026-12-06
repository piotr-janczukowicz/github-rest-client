package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder {

    private GitHubAutomationTriggerFieldSchemaArrayItemsType type;
    private List<String> enumValues;
    private Integer minLength;

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder builder(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString from) {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder()
                .type(from.type())
                .enumValues(from.enumValues())
                .minLength(from.minLength());
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder type(final GitHubAutomationTriggerFieldSchemaArrayItemsType type) {
        this.type = type;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder enumValues(final List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaStringBuilder minLength(final Integer minLength) {
        this.minLength = minLength;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString build() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString(type, enumValues, minLength);
    }
}
