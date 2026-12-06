package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateUserIssueFieldOptionBuilder {

    private Long id;
    private String name;
    private OptionalNull<String> description;
    private GitHubUpdateUserIssueFieldOptionColor color;
    private int priority;

    private GitHubUpdateUserIssueFieldOptionBuilder() {}

    public static GitHubUpdateUserIssueFieldOptionBuilder builder() {
        return new GitHubUpdateUserIssueFieldOptionBuilder();
    }

    public static GitHubUpdateUserIssueFieldOptionBuilder builder(final GitHubUpdateUserIssueFieldOption from) {
        return new GitHubUpdateUserIssueFieldOptionBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority());
    }

    public GitHubUpdateUserIssueFieldOptionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateUserIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateUserIssueFieldOptionBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateUserIssueFieldOptionBuilder color(final GitHubUpdateUserIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateUserIssueFieldOptionBuilder priority(final int priority) {
        this.priority = priority;
        return this;
    }

    public GitHubUpdateUserIssueFieldOption build() {
        return new GitHubUpdateUserIssueFieldOption(id, name, description, color, priority);
    }
}
