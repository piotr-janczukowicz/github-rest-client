package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemFieldBuilder {

    private String id;
    private String label;
    private boolean required;
    private String description;
    private GitHubListAvailableRepoAutomationTriggersItemFieldSchema schema;

    private GitHubListAvailableRepoAutomationTriggersItemFieldBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemFieldBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemFieldBuilder builder(final GitHubListAvailableRepoAutomationTriggersItemField from) {
        return new GitHubListAvailableRepoAutomationTriggersItemFieldBuilder()
                .id(from.id())
                .label(from.label())
                .required(from.required())
                .description(from.description())
                .schema(from.schema());
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemFieldBuilder schema(final GitHubListAvailableRepoAutomationTriggersItemFieldSchema schema) {
        this.schema = schema;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemField build() {
        return new GitHubListAvailableRepoAutomationTriggersItemField(id, label, required, description, schema);
    }
}
