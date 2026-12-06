package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubIssueTypeRequestBuilder {

    private String name;
    private boolean isEnabled;
    private OptionalNull<String> description;
    private OptionalNull<GitHubIssueTypeColor> color;

    private GitHubIssueTypeRequestBuilder() {}

    public static GitHubIssueTypeRequestBuilder builder() {
        return new GitHubIssueTypeRequestBuilder();
    }

    public static GitHubIssueTypeRequestBuilder builder(final GitHubIssueTypeRequest from) {
        return new GitHubIssueTypeRequestBuilder()
                .name(from.name())
                .isEnabled(from.isEnabled())
                .description(from.description())
                .color(from.color());
    }

    public GitHubIssueTypeRequestBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueTypeRequestBuilder isEnabled(final boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitHubIssueTypeRequestBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubIssueTypeRequestBuilder color(final OptionalNull<GitHubIssueTypeColor> color) {
        this.color = color;
        return this;
    }

    public GitHubIssueTypeRequest build() {
        return new GitHubIssueTypeRequest(name, isEnabled, description, color);
    }
}
