package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateLabelPayloadBuilder {

    private String newName;
    private String color;
    private String description;
    private Boolean archived;

    private GitHubUpdateLabelPayloadBuilder() {}

    public static GitHubUpdateLabelPayloadBuilder builder() {
        return new GitHubUpdateLabelPayloadBuilder();
    }

    public static GitHubUpdateLabelPayloadBuilder builder(final GitHubUpdateLabelPayload from) {
        return new GitHubUpdateLabelPayloadBuilder()
                .newName(from.newName())
                .color(from.color())
                .description(from.description())
                .archived(from.archived());
    }

    public GitHubUpdateLabelPayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitHubUpdateLabelPayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateLabelPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateLabelPayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubUpdateLabelPayload build() {
        return new GitHubUpdateLabelPayload(newName, color, description, archived);
    }
}
