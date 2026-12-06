package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateIssueLabelDetailsBuilder {

    private Long id;
    private String name;
    private OptionalNull<String> description;
    private OptionalNull<String> color;

    private GitHubCreateIssueLabelDetailsBuilder() {}

    public static GitHubCreateIssueLabelDetailsBuilder builder() {
        return new GitHubCreateIssueLabelDetailsBuilder();
    }

    public static GitHubCreateIssueLabelDetailsBuilder builder(final GitHubCreateIssueLabelDetails from) {
        return new GitHubCreateIssueLabelDetailsBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color());
    }

    public GitHubCreateIssueLabelDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateIssueLabelDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueLabelDetailsBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateIssueLabelDetailsBuilder color(final OptionalNull<String> color) {
        this.color = color;
        return this;
    }

    public GitHubCreateIssueLabelDetails build() {
        return new GitHubCreateIssueLabelDetails(id, name, description, color);
    }
}
