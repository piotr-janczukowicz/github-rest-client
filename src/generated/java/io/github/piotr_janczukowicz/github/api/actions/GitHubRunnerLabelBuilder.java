package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRunnerLabelBuilder {

    private Long id;
    private String name;
    private GitHubRunnerLabelType type;

    private GitHubRunnerLabelBuilder() {}

    public static GitHubRunnerLabelBuilder builder() {
        return new GitHubRunnerLabelBuilder();
    }

    public static GitHubRunnerLabelBuilder builder(final GitHubRunnerLabel from) {
        return new GitHubRunnerLabelBuilder()
                .id(from.id())
                .name(from.name())
                .type(from.type());
    }

    public GitHubRunnerLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRunnerLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRunnerLabelBuilder type(final GitHubRunnerLabelType type) {
        this.type = type;
        return this;
    }

    public GitHubRunnerLabel build() {
        return new GitHubRunnerLabel(id, name, type);
    }
}
