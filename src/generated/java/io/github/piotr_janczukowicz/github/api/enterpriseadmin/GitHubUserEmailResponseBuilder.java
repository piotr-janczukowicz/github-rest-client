package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserEmailResponseBuilder {

    private String value;
    private String type;
    private Boolean primary;

    private GitHubUserEmailResponseBuilder() {}

    public static GitHubUserEmailResponseBuilder builder() {
        return new GitHubUserEmailResponseBuilder();
    }

    public static GitHubUserEmailResponseBuilder builder(final GitHubUserEmailResponse from) {
        return new GitHubUserEmailResponseBuilder()
                .value(from.value())
                .type(from.type())
                .primary(from.primary());
    }

    public GitHubUserEmailResponseBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUserEmailResponseBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubUserEmailResponseBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubUserEmailResponse build() {
        return new GitHubUserEmailResponse(value, type, primary);
    }
}
