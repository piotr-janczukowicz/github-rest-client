package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectSingleSelectOptionBuilder {

    private String id;
    private GitHubProjectFormattedText name;
    private GitHubProjectFormattedText description;
    private String color;

    private GitHubProjectSingleSelectOptionBuilder() {}

    public static GitHubProjectSingleSelectOptionBuilder builder() {
        return new GitHubProjectSingleSelectOptionBuilder();
    }

    public static GitHubProjectSingleSelectOptionBuilder builder(final GitHubProjectSingleSelectOption from) {
        return new GitHubProjectSingleSelectOptionBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color());
    }

    public GitHubProjectSingleSelectOptionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubProjectSingleSelectOptionBuilder name(final GitHubProjectFormattedText name) {
        this.name = name;
        return this;
    }

    public GitHubProjectSingleSelectOptionBuilder description(final GitHubProjectFormattedText description) {
        this.description = description;
        return this;
    }

    public GitHubProjectSingleSelectOptionBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubProjectSingleSelectOption build() {
        return new GitHubProjectSingleSelectOption(id, name, description, color);
    }
}
