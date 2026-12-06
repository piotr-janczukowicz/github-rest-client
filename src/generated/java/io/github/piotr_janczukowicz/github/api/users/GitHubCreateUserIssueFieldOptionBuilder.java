package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateUserIssueFieldOptionBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCreateUserIssueFieldOptionColor color;
    private int priority;

    private GitHubCreateUserIssueFieldOptionBuilder() {}

    public static GitHubCreateUserIssueFieldOptionBuilder builder() {
        return new GitHubCreateUserIssueFieldOptionBuilder();
    }

    public static GitHubCreateUserIssueFieldOptionBuilder builder(final GitHubCreateUserIssueFieldOption from) {
        return new GitHubCreateUserIssueFieldOptionBuilder()
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority());
    }

    public GitHubCreateUserIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateUserIssueFieldOptionBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateUserIssueFieldOptionBuilder color(final GitHubCreateUserIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubCreateUserIssueFieldOptionBuilder priority(final int priority) {
        this.priority = priority;
        return this;
    }

    public GitHubCreateUserIssueFieldOption build() {
        return new GitHubCreateUserIssueFieldOption(name, description, color, priority);
    }
}
