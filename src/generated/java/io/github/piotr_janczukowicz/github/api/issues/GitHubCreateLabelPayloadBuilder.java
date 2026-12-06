package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateLabelPayloadBuilder {

    private String name;
    private String color;
    private String description;

    private GitHubCreateLabelPayloadBuilder() {}

    public static GitHubCreateLabelPayloadBuilder builder() {
        return new GitHubCreateLabelPayloadBuilder();
    }

    public static GitHubCreateLabelPayloadBuilder builder(final GitHubCreateLabelPayload from) {
        return new GitHubCreateLabelPayloadBuilder()
                .name(from.name())
                .color(from.color())
                .description(from.description());
    }

    public GitHubCreateLabelPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateLabelPayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubCreateLabelPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateLabelPayload build() {
        return new GitHubCreateLabelPayload(name, color, description);
    }
}
