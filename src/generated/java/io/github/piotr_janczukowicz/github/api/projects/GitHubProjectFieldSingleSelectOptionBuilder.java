package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectFieldSingleSelectOptionBuilder {

    private String name;
    private GitHubProjectFieldSingleSelectColor color;
    private String description;

    private GitHubProjectFieldSingleSelectOptionBuilder() {}

    public static GitHubProjectFieldSingleSelectOptionBuilder builder() {
        return new GitHubProjectFieldSingleSelectOptionBuilder();
    }

    public static GitHubProjectFieldSingleSelectOptionBuilder builder(final GitHubProjectFieldSingleSelectOption from) {
        return new GitHubProjectFieldSingleSelectOptionBuilder()
                .name(from.name())
                .color(from.color())
                .description(from.description());
    }

    public GitHubProjectFieldSingleSelectOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubProjectFieldSingleSelectOptionBuilder color(final GitHubProjectFieldSingleSelectColor color) {
        this.color = color;
        return this;
    }

    public GitHubProjectFieldSingleSelectOptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubProjectFieldSingleSelectOption build() {
        return new GitHubProjectFieldSingleSelectOption(name, color, description);
    }
}
