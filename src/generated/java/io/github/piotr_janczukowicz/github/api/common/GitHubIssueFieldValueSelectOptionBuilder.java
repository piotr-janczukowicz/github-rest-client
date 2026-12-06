package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueFieldValueSelectOptionBuilder {

    private long id;
    private String name;
    private String color;

    private GitHubIssueFieldValueSelectOptionBuilder() {}

    public static GitHubIssueFieldValueSelectOptionBuilder builder() {
        return new GitHubIssueFieldValueSelectOptionBuilder();
    }

    public static GitHubIssueFieldValueSelectOptionBuilder builder(final GitHubIssueFieldValueSelectOption from) {
        return new GitHubIssueFieldValueSelectOptionBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color());
    }

    public GitHubIssueFieldValueSelectOptionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueFieldValueSelectOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueFieldValueSelectOptionBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubIssueFieldValueSelectOption build() {
        return new GitHubIssueFieldValueSelectOption(id, name, color);
    }
}
