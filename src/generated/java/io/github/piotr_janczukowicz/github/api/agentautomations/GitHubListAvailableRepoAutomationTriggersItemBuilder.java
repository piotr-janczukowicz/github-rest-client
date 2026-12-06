package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListAvailableRepoAutomationTriggersItemBuilder {

    private String id;
    private String title;
    private String description;
    private List<GitHubListAvailableRepoAutomationTriggersItemField> fields;

    private GitHubListAvailableRepoAutomationTriggersItemBuilder() {}

    public static GitHubListAvailableRepoAutomationTriggersItemBuilder builder() {
        return new GitHubListAvailableRepoAutomationTriggersItemBuilder();
    }

    public static GitHubListAvailableRepoAutomationTriggersItemBuilder builder(final GitHubListAvailableRepoAutomationTriggersItem from) {
        return new GitHubListAvailableRepoAutomationTriggersItemBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .fields(from.fields());
    }

    public GitHubListAvailableRepoAutomationTriggersItemBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItemBuilder fields(final List<GitHubListAvailableRepoAutomationTriggersItemField> fields) {
        this.fields = fields;
        return this;
    }

    public GitHubListAvailableRepoAutomationTriggersItem build() {
        return new GitHubListAvailableRepoAutomationTriggersItem(id, title, description, fields);
    }
}
