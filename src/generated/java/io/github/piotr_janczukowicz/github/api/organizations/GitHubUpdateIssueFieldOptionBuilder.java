package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateIssueFieldOptionBuilder {

    private Long id;
    private String name;
    private OptionalNull<String> description;
    private GitHubIssueFieldOptionColor color;
    private int priority;

    private GitHubUpdateIssueFieldOptionBuilder() {}

    public static GitHubUpdateIssueFieldOptionBuilder builder() {
        return new GitHubUpdateIssueFieldOptionBuilder();
    }

    public static GitHubUpdateIssueFieldOptionBuilder builder(final GitHubUpdateIssueFieldOption from) {
        return new GitHubUpdateIssueFieldOptionBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority());
    }

    public GitHubUpdateIssueFieldOptionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueFieldOptionBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateIssueFieldOptionBuilder color(final GitHubIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateIssueFieldOptionBuilder priority(final int priority) {
        this.priority = priority;
        return this;
    }

    public GitHubUpdateIssueFieldOption build() {
        return new GitHubUpdateIssueFieldOption(id, name, description, color, priority);
    }
}
