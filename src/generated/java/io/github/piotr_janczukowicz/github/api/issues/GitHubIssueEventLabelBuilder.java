package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventLabelBuilder {

    private String name;
    private String color;

    private GitHubIssueEventLabelBuilder() {}

    public static GitHubIssueEventLabelBuilder builder() {
        return new GitHubIssueEventLabelBuilder();
    }

    public static GitHubIssueEventLabelBuilder builder(final GitHubIssueEventLabel from) {
        return new GitHubIssueEventLabelBuilder()
                .name(from.name())
                .color(from.color());
    }

    public GitHubIssueEventLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueEventLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubIssueEventLabel build() {
        return new GitHubIssueEventLabel(name, color);
    }
}
