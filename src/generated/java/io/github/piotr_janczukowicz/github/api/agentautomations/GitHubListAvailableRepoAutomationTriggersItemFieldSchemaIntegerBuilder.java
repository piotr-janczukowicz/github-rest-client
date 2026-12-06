package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder {

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType type;
    private List<Integer> enumValues;
    private Integer minimum;
    private Integer maximum;

    private GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder builder(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger from) {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder()
                .type(from.type())
                .enumValues(from.enumValues())
                .minimum(from.minimum())
                .maximum(from.maximum());
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder type(final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType type) {
        this.type = type;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder enumValues(final List<Integer> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder minimum(final Integer minimum) {
        this.minimum = minimum;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerBuilder maximum(final Integer maximum) {
        this.maximum = maximum;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger build() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger(type, enumValues, minimum, maximum);
    }
}
