package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateIssueFieldOptionBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubIssueFieldOptionColor color;
    private int priority;

    private GitHubCreateIssueFieldOptionBuilder() {}

    public static GitHubCreateIssueFieldOptionBuilder builder() {
        return new GitHubCreateIssueFieldOptionBuilder();
    }

    public static GitHubCreateIssueFieldOptionBuilder builder(final GitHubCreateIssueFieldOption from) {
        return new GitHubCreateIssueFieldOptionBuilder()
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority());
    }

    public GitHubCreateIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueFieldOptionBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateIssueFieldOptionBuilder color(final GitHubIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubCreateIssueFieldOptionBuilder priority(final int priority) {
        this.priority = priority;
        return this;
    }

    public GitHubCreateIssueFieldOption build() {
        return new GitHubCreateIssueFieldOption(name, description, color, priority);
    }
}
